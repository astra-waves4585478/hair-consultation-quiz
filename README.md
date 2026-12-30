# Hair consultation quiz

**Know what to ask for before you sit in the chair.**

Ever left the salon with a cut you did not ask for? This quiz works out what suits your face, your hair and your life. Then it writes the message for your stylist, so you get what you came for.

Free. No account. No adverts. Works offline. Nothing leaves your phone.

![Two screens from the result: haircuts that suit you, and a ready-made message for your stylist](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/results.png)

## What it does

- **Finds what suits you.** The length, shape, fringe, parting and finish that fit your face shape, your features and your hair type. The length you want is shown beside it.
- **Measures your face from a photo.** Face shape, facial thirds, eye spacing, side profile and the short hair test, with no ruler. The photo stays on your device.
- **Names the haircuts.** Ideas from a library of 30 cuts, each with why it suits you, what to watch for and exactly what to ask for.
- **Plans your colour.** What it takes to get from the colour you have to the colour you want, where to place it to flatter your face, what to do with grey, and whether the upkeep fits your life. Not sure what colour? It suggests one.
- **Writes the message for your stylist.** Ready to copy and send, with a short version to say on the phone.
- **Shows you first.** A ready-made prompt for an AI app, to see current and past haircuts and hairstyles on your own photo before you book.
- **Speaks up for you.** Sensory needs, allergies and hearing aids go into the message, so you do not have to explain them out loud.
- **Tells you what to steer clear of**, and why.

![The photo measuring tool, shown on a drawing of a face, and the colour wheel](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/measure-and-colour.png)

## It is for you if

- You never know what to ask for.
- You freeze in the chair, or find it hard to speak up.
- You want a change, but do not know what would suit you.
- Salons are hard for you: the noise, the small talk, the touch or the smells.
- You are tired of paying for a cut or colour you did not want.

![Two more screens from the result: your colour plan, and the prompt for seeing styles on your own photo](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/colour-plan-and-try-on.png)

## How to use it

Download `index.html` and open it in any web browser, on a phone or a computer. That one file is the whole app.

- Choose the topics you want, then tap through the questions. Some questions only show after certain answers.
- Skip anything you are not sure about. You can go back later and answer only the ones you skipped.
- Not sure of your face shape? Measure it on a photo: you move the guides, and the quiz works out the shape. The photo stays on your device.
- Colour is picked on a colour wheel: how dark, then which tone. Tap a pick again to undo it.
- On the summary, copy the **Message for your stylist** and text or email it before you go, or show it on your phone.
- To see ideas on yourself first, copy the prompt under **See it on you first** into an AI app that can edit photos, and add your own photo. Try more than one AI app: each one draws it differently.
- Use **Copy everything as text** or **Save as a file** to keep the whole summary.

![The start screen, where you choose your topics, and a question with the Measure from a photo button](https://raw.githubusercontent.com/astra-waves4585478/hair-consultation-quiz/main/screenshots/start-and-question.png)

The pictures use made-up answers. The face in the measuring tool is a drawing.

## Android app

`android/Hair-consultation-quiz.apk` is the same quiz as an Android app (version 2.6, for Android 6 or newer).

- It asks for no permissions and has no internet access.
- It is not on the Play Store. Download the file on your phone, open it, and allow the install when Android asks.
- The source is in the `android` folder, so you can see exactly what the app does.

## How the quiz decides

`decision-tree.html` shows the full logic: every question, every answer, and what each answer does to the length, the haircuts, the colour plan and the message. Every answer changes something in the result. It also has a card for each haircut listing every answer that pushes it up, down or out. Download it and open it in a browser.

It is made from the quiz's own logic, so it matches what the quiz does.

## Privacy

- No account, no sign-up, no tracking, no adverts.
- Your answers are saved only in your own browser (local storage) so you can pick up where you left off. They are never sent anywhere.
- A photo you measure is read in the page only. It is not saved and not uploaded.
- The page makes no outside requests. The font is built into the file, so it works offline.
- The AI prompt is only text for you to copy. The quiz sends nothing to any AI. If you paste it into an AI app with a photo, the photo goes to that app, so check how it uses photos first. Health, allergy, sensory and body answers are left out of the prompt.
- **Start again** wipes your saved answers.

## Good to know

These are rules of thumb, not laws. They are a starting point for a conversation with your hairdresser, not a replacement for one. Colour most of all: the strand test and your colourist decide.

## Copyright

© 2026 astra-waves4585478. All rights reserved.

You are welcome to use the quiz. Please do not copy, change or republish it, or any part of it, without permission. This is not an open-source project: the code is public so you can see exactly what the app does with your answers. The full notice is in `LICENSE`.

## Font

The quiz is set in [Lexend](https://github.com/googlefonts/lexend), which is used under the SIL Open Font License 1.1. That licence covers the font only. It is in `fonts/LICENSE-Lexend.txt`.
