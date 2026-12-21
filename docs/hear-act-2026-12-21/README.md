# Hear and try together — P4 in progress

P4 uses the five existing classroom action directions and their existing artwork.
It adds an adult-led practice from the School Start hub with a visible direction,
manual replay, an optional picture model and a bilingual suggestion for trying the
direction with real objects and an adult.

The activity has no round, answer control, scoring, progress journal or physical
success event. Selecting a direction changes the cue; the app does not observe
whether the child tries it. Sound Off and unavailable speech provide a read-together
fallback. The selected cue restores through Options and Android recreation, and
audio follows existing visibility/cancellation handling.

## Validation

`./gradlew assembleDebug` passed after wiring the new hub route. Compose layout and
route restoration checks have not run yet. Physical-action suggestions and German
wording still need adult review in context.
