# Getting dressed vocabulary — P3 in progress

The P3 clothing slice adds four canonical words while retaining the existing
Everyday category and all original item IDs. It includes a small adult-led
Getting Dressed activity and explicit noun-number phrase records.

## Current implementation

- Clothing category: **sock / Socke**, **coat / Mantel**, **hat / Hut**, and
  **glove / Handschuh**, each with an explicit EN/DE sentence and find prompt.
- Vocabulary total: 30 items across five independent categories. The original
  four-word Everyday pack is unchanged; the existing `clothing.shoe` record stays
  in Everyday and is referenced by Getting Dressed.
- One and Many now defines 14 nouns and 42 explicit bilingual count phrases.
  New revision 3/content 1.3 rounds sample 4 clothing + 6 established nouns in
  ten-question rounds, or 2 clothing + 3 established nouns in five-question
  rounds. Old revision 1/content 1.1 and revision 2/content 1.2 repositories are
  kept for restoration. Existing IDs and meanings are retained.
- Getting Dressed lets the child choose a clothing item, see its canonical picture
  and sentence, and manually hear the sentence. Trying clothes is an adult-led
  invitation, with no score or inferred success. Sound Off and unavailable speech
  explain a spoken-together fallback.

The 14-noun pool means a ten-question round cannot include every noun. Current
rounds select unique nouns, with clothing/familiar counts above. The focused
determinism and coverage tests passed across seeds 0–100 for both round lengths.

## Artwork and sources

Original 1254×1254 PNG masters are retained in `artwork/`; 90-quality WebP assets
are packaged in `app/src/main/assets/vocabulary/clothing/`. The four packaged files
sum to **1,008,200 bytes (984.6 KiB)**, below the plan's 2 MiB working budget.
Each image was visually inspected at full size and after conversion. They show one
sock, a long coat, a brimmed hat, and one five-finger glove. No words are baked in.

| Asset | Prompt focus | Master |
| --- | --- | --- |
| `sock.webp` | One blue ankle sock, opening visible; not a pair | `artwork/sock-master.png` |
| `coat.webp` | One long red coat on a hanger; not a short jacket | `artwork/coat-master.png` |
| `hat.webp` | One green brimmed Hut; not a beanie/cap | `artwork/hat-master.png` |
| `glove.webp` | One ochre five-finger winter glove; not a pair | `artwork/glove-master.png` |

Duden confirms the chosen senses and plural forms: [Socke](https://www.duden.de/rechtschreibung/Socke), [Mantel](https://www.duden.de/rechtschreibung/Mantel), [Hut](https://www.duden.de/rechtschreibung/Hut_Kopfbedeckung), and [Handschuh](https://www.duden.de/rechtschreibung/Handschuh).

The built-in image generator prompts were: “One child-sized long winter coat,
front view, clearly a long coat with sleeves and buttons, hanging neatly on a
simple wooden hanger”; “one single child's ankle sock, upright with opening
visible, unmistakably one sock (not a pair)”; “one child's classic brimmed felt
hat, unmistakably a Hut with a firm brim (not a soft beanie or cap)”; and “one
single child's winter glove, thumb and four-finger shape clearly visible,
unmistakably one glove (not a pair).” Each used a friendly gouache/pencil picture
card style, cream paper, one centered object, generous margins, and no people,
text, logo, border or watermark.

## Compatibility and validation

The code retains explicit v1 and v2 noun-number repositories and routes new rounds
to v3. The actual v2 5/10 wrong/solved/completed journal pairs were captured from
published commit `06d85f4`; see
[`noun-number-v2/README.md`](../../app/src/test/resources/noun-number-v2/README.md).
The v1 fixture bytes remain unchanged. The focused JVM unit selection passed,
including byte-exact v1/v2 restore and continuation, progress-origin preservation,
new-round mix/determinism, content and routing. Both `assembleDebug` and
`assembleDebugAndroidTest` passed. No emulator was attached, so Compose screen
instrumentation has compiled but has not run. Independent child recognition and
physical-device German speech review remain separate acceptance checks.
