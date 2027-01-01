# Hair consultation quiz

**Know what to ask for before you sit in the chair.**

Ever left the salon with a cut you did not ask for? Or been talked into a look that did not suit you? This quiz takes you through a full consultation: your face, your hair and your life. Then it writes the message for your stylist, so you get what you came for.

It shows what hairdressing theory says is optimal for you. It is a guide, not a rule. The choice is always yours. It is a starting point for a talk with your hairdresser, not a replacement for one. They are the expert: they can see your hair up close and fine-tune this for you. With colour, the strand test shows what your hair can take.

No AI runs inside this quiz. It is built on hairdressing knowledge and expertise. It has one optional AI prompt, for seeing styles on your own photo.

Free. No account. No adverts. Works offline. Nothing leaves your phone.

**[Open the quiz](https://astra-waves4585478.github.io/hair-consultation-quiz/)** · **[See how it decides](https://astra-waves4585478.github.io/hair-consultation-quiz/decision-tree.html)** · **[Tell us what it got wrong](https://github.com/astra-waves4585478/hair-consultation-quiz/issues)**

![The results page: an at-a-glance card, five colour blocks and the haircut ideas](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/results.png)

Picture: the results page. Every picture on this page shows made-up answers, not a real person's.

## What it does

- **Asks what a proper consultation asks.** Face shape, features, hair type, growth patterns, your routine, and what you will not have. A photo alone cannot tell anyone that.
- **Shows what hairdressing theory says is optimal for you.** The length, shape, fringe, parting and finish, with named haircuts from a library of 39. The same answers always give the same result.
- **Says how it should be cut, for every hair type.** Straight, wavy, curly and coily, types 1 to 4c: the cutting techniques that work with your hair, and the ones to be careful with.
- **Plans your colour.** From the colour you have to the colour you want. Placement, grey, upkeep and budget are checked against each other.
- **Gives you the words.** A message for your stylist, ready to copy and send, and a short version for the phone. Sensory needs, allergies, hair loss and hearing aids go in, so you do not have to explain them out loud.
- **Measures your face from a photo,** with no ruler. The photo stays on your device.
- **Shows you first, if you want.** One optional prompt for an AI app. It tells the AI what a photo cannot: your hair type, what theory says is optimal for you, and what fits your life. Then it asks for a lookbook of 8 styles on your own photo, with your face left alone.

![The photo measuring tool, shown on a drawing of a face, and the colour wheel](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/measure-and-colour.png)

Picture: the photo measuring tool and the colour wheel. The face in it is a drawing, not a real person.

## It is for you if

- You never know what to ask for.
- You freeze in the chair, or find it hard to speak up.
- You want a change, but do not know where to start.
- Salons are hard for you: the noise, the small talk, the touch or the smells.
- You are tired of paying for a cut or colour you did not want.

Hairdressers and trainees: it also works as a consultation checklist, so nothing gets missed.

![How your hair should be cut, and the message for your stylist](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/how-it-is-cut-and-message.png)

Picture: how your hair should be cut, and the message for your stylist.

## How to use it

Open the quiz from the link at the top, or download `index.html` and open it in any web browser, on a phone or a computer. That one file is the whole app.

- Choose the topics you want, then tap through the questions. Some questions only show after certain answers.
- Skip anything you are not sure about. You can go back later and answer only the ones you skipped.
- Not sure of your face shape? Measure it on a photo: you move the guides, and the quiz works out the shape.
- Colour is picked on a colour wheel: how dark, then which tone. Tap a pick again to undo it.
- Want more ideas? Say yes to "a variety of looks". You get two extras: one a step shorter and one a step longer.
- On the summary, open **For your stylist**. Copy the message and text or email it before you go, or show it on your phone.
- To see ideas on yourself first, open **See it on you**. Copy the prompt into an AI app that can edit photos, and add your own photo.
- Use **Copy everything as text** or **Save as a file** to keep the whole summary.

![Your colour plan, and the prompt for seeing styles on your own photo](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/colour-plan-and-try-on.png)

Picture: a colour plan, and the prompt for seeing styles on your own photo.

## See how it works, and help make it better

Nothing is hidden. This quiz gets better when people can see why it said what it said.

- **[The decision tree](https://astra-waves4585478.github.io/hair-consultation-quiz/decision-tree.html)** shows every question, every answer and what each one does to the result. It is built from the quiz's own logic, so it cannot drift from it.
- **`index.html`** is the whole quiz in one file you can read.
- **`android/`** has the source for the Android app.

If the quiz got something wrong for you, or your hair type, face or style is not covered well, please [open an issue](https://github.com/astra-waves4585478/hair-consultation-quiz/issues). Hairdressers and colourists: your corrections are especially welcome. Say what you answered and what you expected. Please do not post photos of yourself or anything private.

## Android app

`android/Hair-consultation-quiz.apk` is the same quiz as an Android app (version 3.0, for Android 6 or newer).

- It asks for no permissions and has no internet access.
- It is not on the Play Store. Download the file on your phone, open it, and allow the install when Android asks.

![The start screen, where you choose your topics, and a question with the Measure from a photo button](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/start-and-question.png)

Picture: the start screen, and a question with the "Measure from a photo" button.

## Privacy

- No account, no sign-up, no tracking, no adverts.
- Your answers are saved only in your own browser (local storage) so you can pick up where you left off. They are never sent anywhere.
- A photo you measure is read in the page only. It is not saved and not uploaded.
- The page makes no outside requests. The font is built into the file, so it works offline.
- The AI prompt is only text for you to copy. The quiz sends nothing to any AI. If you paste it into an AI app with a photo, the photo goes to that app, so check how it uses photos first.
- Health and allergy answers are left out of the AI prompt. So are hair loss and added hair: hair loss goes in only as a plain style limit, such as length kept over one area. A sensory need goes in the same way. Your height and build are in it, so the AI can judge length and volume. Read the prompt before you copy it, and delete any line you would rather not share.
- **Start again** wipes your saved answers.

## New in version 3.0: what feedback changed

- **It sounded like it was pushing one style.** A length is now named by where the hair ends, such as collarbone length. Style names are only used for named cuts.
- **It read like orders.** "Best", "suits you" and "steer clear" are now "most flattering" and "be careful with". It says up front that it is a guide, that your hairdresser is the expert, and that the choice is yours.
- **People took it for an AI.** No AI runs inside it, and the first screen now says so.
- **Grey hair.** The hard line at the roots is treated as the problem, not the grey. Grey blending, a see-through cover, and a new answer for three quarters or more grey. No warm tones go on grey or white hair.
- **Budget.** A new question, separate from how often you visit.
- **Hair loss.** A patch with no hair has its own answer and advice: cover it first, or design it into the cut. It is flagged for the stylist and kept out of the AI prompt.
- **Added hair.** Extensions, toppers and wigs: what each one needs, and the pull it puts on your hair.
- **Widow's peak.** It now leads the parting. It is a growth pattern, and is never treated as thinning.
- **Dark mode changed the colours.** A phone in dark mode could re-colour the quiz and hide its pictures. It now always shows its true colours.
- **Razor on coarse hair, and very light blonde on thin hair.** Each is called what it is: a specialist's job, and high risk. Neither is ruled out.

## New in version 2.9

- **The cut ideas were all one cut.** They now come from different families of cut.
- **It could say that nothing fitted.** It never says that now. It shows the closest cuts and what to adjust.
- **Needing to tie hair back ruled lengths out.** Now it adds a plain note on what ties back. Only ear to chin length is passed over as the main length, because it cannot be tied back.
- **A length you did not want could still come up.** A length you say no to is never offered.
- **The result was a wall of text.** It now opens with an at-a-glance card, then five colour blocks.
- **The AI pictures came out different every time.** The prompt now asks for the same lookbook each time.
- **Curly and coily hair was not covered well.** Hair type labels from 1 to 4c, cuts for coils, and how to cut each hair type.
- **A second, independent check of the logic.** It found contradictions inside some results. Those are fixed, and each one has a test.

## Copyright

© 2026 astra-waves4585478. All rights reserved.

You are welcome to use the quiz, read how it works and suggest improvements. Please do not copy, change or republish it, or any part of it, without permission. This is not an open-source project. The full notice is in `LICENSE`.

## Font

The quiz is set in [Lexend](https://github.com/googlefonts/lexend), which is used under the SIL Open Font License 1.1. That licence covers the font only. It is in `fonts/LICENSE-Lexend.txt`.
