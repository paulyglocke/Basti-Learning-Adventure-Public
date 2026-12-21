#!/usr/bin/env python3
"""Build a paged local review gallery using original images; creates no image files."""
from pathlib import Path
import csv,json
root=Path(__file__).parent
rows=[r for r in csv.DictReader((root/'evidence/assets.csv').open()) if r['format']]
html='''<!doctype html><html lang="en"><meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Basti artwork inventory</title>
<style>body{font:17px system-ui;margin:2rem;color:#242124;background:#faf7ed}h1{font-size:2rem}input,select,button{font:inherit;padding:.6rem;margin:.3rem;max-width:90vw}main{display:grid;grid-template-columns:repeat(auto-fit,minmax(270px,1fr));gap:1rem}figure{background:white;border:1px solid #ccc;padding:1rem;margin:0;border-radius:10px}img{width:100%;height:230px;object-fit:contain;background:repeating-conic-gradient(#eee 0% 25%,#fff 0% 50%) 0 0/24px 24px}figcaption{overflow-wrap:anywhere;line-height:1.5}a{color:#256a62}</style>
<h1>Basti artwork inventory</h1><p><a href="README.md">Senior review</a> · <a href="evidence/inventory.json">Measured inventory</a></p><p>All 297 main-asset images passed decode/verification. This browser displays the original files unchanged, 18 per page. Decoder success does not establish educational correctness, phone legibility or full visual approval.</p><label>Find <input id="q" type="search" placeholder="Name or path"></label><label>Family <select id="family"><option value="">All</option></select></label><p><button id="prev">Previous</button><span id="status" aria-live="polite"></span><button id="next">Next</button></p><main id="items"></main>
<script>
const data=DATA;
const family=document.getElementById('family'),q=document.getElementById('q'),items=document.getElementById('items');
for(const name of [...new Set(data.map(r=>r.path.split('/')[0]))].sort()){const o=document.createElement('option');o.value=name;o.textContent=name;family.append(o)}
let page=0;
function render(){const filtered=data.filter(r=>(!family.value||r.path.startsWith(family.value+'/'))&&r.path.toLowerCase().includes(q.value.toLowerCase()));const pages=Math.max(1,Math.ceil(filtered.length/18));page=Math.min(page,pages-1);items.replaceChildren();for(const r of filtered.slice(page*18,(page+1)*18)){const f=document.createElement('figure'),a=document.createElement('a'),i=document.createElement('img'),c=document.createElement('figcaption');a.href='../../app/src/main/assets/'+r.path.split('/').map(encodeURIComponent).join('/');i.src=a.href;i.loading='lazy';i.alt=r.path;i.decoding='async';a.append(i);c.textContent=r.path+' · '+r.width+'×'+r.height+' · '+r.mode+' · '+(r.bytes/1048576).toFixed(2)+' MiB';f.append(a,c);items.append(f)}document.getElementById('status').textContent=filtered.length+' images · page '+(page+1)+' / '+pages;document.getElementById('prev').disabled=page===0;document.getElementById('next').disabled=page===pages-1}
q.oninput=family.onchange=()=>{page=0;render()};document.getElementById('prev').onclick=()=>{page--;render()};document.getElementById('next').onclick=()=>{page++;render()};render();
</script></html>'''
(root/'index.html').write_text(html.replace('const data=DATA;','const data='+json.dumps(rows,ensure_ascii=False).replace('</','<\\/')+';')+'\n')
print('Paged original-artwork gallery created:',len(rows),'images')
