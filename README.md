# Hair consultation quiz

**Know what to ask for before you sit in the chair.**

Ever left the salon with a cut you did not ask for? This quiz works out what suits your face, your hair and your life. Then it writes the message for your stylist, so you get what you came for.

Free. No account. No adverts. Works offline. Nothing leaves your phone.

**[Open the quiz](https://astra-waves4585478.github.io/hair-consultation-quiz/)** · **[See how it decides](https://astra-waves4585478.github.io/hair-consultation-quiz/decision-tree.html)** · **[Tell us what it got wrong](https://github.com/astra-waves4585478/hair-consultation-quiz/issues)**

![The result page: an at-a-glance card and five colour blocks, and the haircuts that suit you](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/results.png)

## What it does

- **Finds what suits you.** The length, shape, fringe, parting and finish that fit your face shape, your features and your hair type. The length you want is shown beside it.
- **Gives you the answer first.** The result opens with your best length, your top cut and your colours. The detail sits in five colour blocks that you open when you want it.
- **Measures your face from a photo.** Face shape, facial thirds, eye spacing, side profile and the short hair test, with no ruler. The photo stays on your device.
- **Names the haircuts.** Ideas from a library of 39 cuts, each with why it suits you, what to watch for and exactly what to ask for. The ideas are never three versions of the same cut.
- **Says how it should be cut.** The cutting techniques that suit your hair, and the ones to avoid, worked out from strand thickness, density and curl pattern together.
- **Covers every hair type.** Straight, wavy, curly and coily hair, types 1 to 4c, with cuts shaped for coils and afro-textured hair.
- **Plans your colour.** What it takes to get from the colour you have to the colour you want, where to place it to flatter your face, what to do with grey, and whether the upkeep fits your life. Not sure what colour? It suggests one.
- **Writes the message for your stylist.** Ready to copy and send, with a short version to say on the phone.
- **Shows you first.** A ready-made prompt for an AI app. It makes a lookbook of 8 current and past styles on your own photo, with your face left alone.
- **Speaks up for you.** Sensory needs, allergies and hearing aids go into the message, so you do not have to explain them out loud.
- **Tells you what to steer clear of**, and why.

![The photo measuring tool, shown on a drawing of a face, and the colour wheel](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/measure-and-colour.png)

## It is for you if

- You never know what to ask for.
- You freeze in the chair, or find it hard to speak up.
- You want a change, but do not know what would suit you.
- Salons are hard for you: the noise, the small talk, the touch or the smells.
- You are tired of paying for a cut or colour you did not want.

![How your hair should be cut, and the message for your stylist](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/how-it-is-cut-and-message.png)

## How to use it

Open the quiz from the link at the top, or download `index.html` and open it in any web browser, on a phone or a computer. That one file is the whole app.

- Choose the topics you want, then tap through the questions. Some questions only show after certain answers.
- Skip anything you are not sure about. You can go back later and answer only the ones you skipped.
- Not sure of your face shape? Measure it on a photo: you move the guides, and the quiz works out the shape. The photo stays on your device.
- Not sure of your curl pattern? The question has a drawn chart, from type 1 to 4c.
- Colour is picked on a colour wheel: how dark, then which tone. Tap a pick again to undo it.
- Want more ideas? Say yes to "a variety of looks". You get two extras under your best cuts: one a step shorter and one a step longer.
- On the summary, open **For your stylist**. Copy the message and text or email it before you go, or show it on your phone.
- To see ideas on yourself first, open **See it on you**. Copy the prompt into an AI app that can edit photos, and add your own photo. Try more than one AI app: each one draws it differently.
- Use **Copy everything as text** or **Save as a file** to keep the whole summary.

![Your colour plan, and the prompt for seeing styles on your own photo](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/colour-plan-and-try-on.png)

The pictures use made-up answers. The face in the measuring tool is a drawing.

## New in version 2.9: what feedback changed

People tried it and said where it went wrong. This is what changed.

- **The cut ideas were all one cut.** They now come from different families of cut.
- **It could say that nothing fitted.** It never says that now. If no named cut fits everything, it shows the closest ones and what to adjust, and the AI prompt fills the gap with current styles.
- **Needing to tie hair back ruled lengths out.** Now it adds a plain note on what ties back: mostly one length, down to the base of the neck. Only a bob is passed over as the main length, because it cannot be tied back.
- **A length you did not want could still come up.** A length you say no to is never offered.
- **The result was a wall of text.** It now opens with an at-a-glance card, then five colour blocks.
- **The AI pictures came out different every time.** The prompt now asks for the same lookbook each time. It gives the AI your building blocks, not a recipe.
- **Curly and coily hair was not covered well.** Hair type labels from 1 to 4c, cuts for coils, and how to cut each hair type.
- **A second, independent check of the logic.** It found contradictions inside some results, such as a cut idea that broke a need you had stated. Those are fixed, and each one now has a test.
- **Colour.** A vivid colour is faded or removed, not cancelled. A balayage you like is left alone. Pastels, deep fashion colours on dark hair, coily hair and thinning hair each get their own advice.

## See how it works, and help make it better

Nothing is hidden. This quiz gets better when people can see why it said what it said.

- **[The decision tree](https://astra-waves4585478.github.io/hair-consultation-quiz/decision-tree.html)** shows every question, every answer and what each one does to the result. It is built from the quiz's own logic, so it cannot drift from it.
- **`index.html`** is the whole quiz in one file you can read.
- **`android/`** has the source for the Android app.

If the quiz got something wrong for you, or your hair type, face or style is not covered well, please [open an issue](https://github.com/astra-waves4585478/hair-consultation-quiz/issues). Hairdressers and colourists: your corrections are especially welcome. Say what you answered and what you expected. Please do not post photos of yourself or anything private.

## Android app

`android/Hair-consultation-quiz.apk` is the same quiz as an Android app (version 2.9, for Android 6 or newer).

- It asks for no permissions and has no internet access.
- It is not on the Play Store. Download the file on your phone, open it, and allow the install when Android asks.

![The start screen, where you choose your topics, and a question with the Measure from a photo button](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/start-and-question.png)

## Privacy

- No account, no sign-up, no tracking, no adverts.
- Your answers are saved only in your own browser (local storage) so you can pick up where you left off. They are never sent anywhere.
- A photo you measure is read in the page only. It is not saved and not uploaded.
- The page makes no outside requests. The font is built into the file, so it works offline.
- The AI prompt is only text for you to copy. The quiz sends nothing to any AI. If you paste it into an AI app with a photo, the photo goes to that app, so check how it uses photos first.
- Health and allergy answers are left out of the AI prompt. A sensory need goes in only as a plain style limit, such as nothing on the neck. Your height and build are in it, so the AI can judge length and volume. Read the prompt before you copy it, and delete any line you would rather not share.
- **Start again** wipes your saved answers.

## Good to know

These are rules of thumb, not laws. They are a starting point for a conversation with your hairdresser, not a replacement for one. Colour most of all: the strand test and your colourist decide.

## Copyright

© 2026 astra-waves4585478. All rights reserved.

You are welcome to use the quiz, read how it works and suggest improvements. Please do not copy, change or republish it, or any part of it, without permission. This is not an open-source project. The full notice is in `LICENSE`.

## Font

The quiz is set in [Lexend](https://github.com/googlefonts/lexend), which is used under the SIL Open Font License 1.1. That licence covers the font only. It is in `fonts/LICENSE-Lexend.txt`.
