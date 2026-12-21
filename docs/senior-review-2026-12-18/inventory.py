#!/usr/bin/env python3
"""Read-only source/APK/artwork inventory; writes audit JSON/CSV only, no image writes."""
from pathlib import Path
import collections,csv,hashlib,json,subprocess,zipfile
from PIL import Image
ROOT=Path(__file__).resolve().parents[2]
OUT=Path(__file__).parent/'evidence'
OUT.mkdir(exist_ok=True)
def sha(p):return hashlib.sha256(p.read_bytes()).hexdigest()
def groups(paths,key):
 out=collections.defaultdict(lambda:dict(files=0,bytes=0))
 for p in paths:
  row=out[key(p)];row['files']+=1;row['bytes']+=p.stat().st_size
 return dict(sorted(out.items(),key=lambda x:x[1]['bytes'],reverse=True))
tracked=[ROOT/p for p in subprocess.check_output(['git','ls-files','-z'],cwd=ROOT).decode().split('\0') if p]
main=ROOT/'app/src/main/assets'
assets=sorted(p for p in main.rglob('*') if p.is_file())
rows=[];hashes=collections.defaultdict(list)
for p in assets:
 digest=sha(p);hashes[digest].append(p.relative_to(main).as_posix())
 row=dict(path=p.relative_to(main).as_posix(),bytes=p.stat().st_size,sha256=digest,format='',width='',height='',mode='',frames='',error='')
 if p.suffix.lower() in {'.png','.jpg','.jpeg','.webp','.gif'}:
  try:
   with Image.open(p) as im:
    row.update(format=im.format,width=im.width,height=im.height,mode=im.mode,frames=getattr(im,'n_frames',1));im.verify()
   with Image.open(p) as im:im.load()
  except Exception as e:row['error']=str(e)
 rows.append(row)
with (OUT/'assets.csv').open('w',newline='') as f:
 w=csv.DictWriter(f,fieldnames=rows[0].keys());w.writeheader();w.writerows(rows)
kt=list((ROOT/'app/src/main/java').rglob('*.kt'))
js=list(main.glob('*.js'))
summary=dict(commit=subprocess.check_output(['git','rev-parse','HEAD'],cwd=ROOT,text=True).strip(),
 tracked=groups(tracked,lambda p:p.relative_to(ROOT).parts[0]),
 asset_groups=groups(assets,lambda p:p.relative_to(main).parts[0]),
 assets=dict(files=len(assets),bytes=sum(p.stat().st_size for p in assets),images=sum(bool(r['format']) for r in rows),image_errors=[r for r in rows if r['error']],
  extensions=dict(collections.Counter(p.suffix.lower() for p in assets)),
  duplicates=[dict(sha256=h,paths=paths,bytes=next(r['bytes'] for r in rows if r['sha256']==h),reclaimable_bytes=(len(paths)-1)*next(r['bytes'] for r in rows if r['sha256']==h)) for h,paths in hashes.items() if len(paths)>1],
  largest=sorted(rows,key=lambda r:r['bytes'],reverse=True)[:30]),
 main_kotlin=dict(files=len(kt),lines=sum(len(p.read_text().splitlines()) for p in kt),largest=sorted([dict(path=p.relative_to(ROOT).as_posix(),lines=len(p.read_text().splitlines())) for p in kt],key=lambda r:r['lines'],reverse=True)[:15]),
 javascript=[dict(path=p.relative_to(ROOT).as_posix(),lines=len(p.read_text().splitlines()),bytes=p.stat().st_size) for p in js])
apk=ROOT/'app/build/outputs/apk/debug/app-debug.apk'
if apk.exists():
 with zipfile.ZipFile(apk) as z:
  table=collections.defaultdict(lambda:dict(files=0,raw_bytes=0,compressed_bytes=0))
  for info in z.infolist():
   key='/'.join(info.filename.split('/')[:2]) if info.filename.startswith('assets/') else info.filename.split('/')[0]
   r=table[key];r['files']+=1;r['raw_bytes']+=info.file_size;r['compressed_bytes']+=info.compress_size
  crc=z.testzip()
  summary['apk']=dict(path=apk.relative_to(ROOT).as_posix(),bytes=apk.stat().st_size,sha256=sha(apk),crc_error=crc,groups=dict(sorted(table.items(),key=lambda r:r[1]['compressed_bytes'],reverse=True)))
(OUT/'inventory.json').write_text(json.dumps(summary,indent=2)+'\n')
print(json.dumps({k:v for k,v in summary.items() if k not in ['tracked','asset_groups','javascript','apk']},indent=2)[:500])
print('Inventory saved:',len(assets),'assets;',summary['assets']['images'],'images;',len(summary['assets']['image_errors']),'image errors')
