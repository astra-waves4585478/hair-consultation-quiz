# Hair consultation quiz

A tap-through quiz that turns hairdressing consultation rules of thumb into one personal summary you can take to a stylist.

<p align="center">
  <img src="screenshots/start.png" width="250" alt="Start screen: choose the topics you want to check">
  <img src="screenshots/question.png" width="250" alt="A question screen: face shape, with a button to measure from a photo">
  <img src="screenshots/measure.png" width="250" alt="The measuring tool, shown on a drawing of a face">
</p>
<p align="center">
  <img src="screenshots/colour-wheel.png" width="250" alt="The colour picker: how dark, then which tone on a colour wheel">
  <img src="screenshots/cut-ideas.png" width="250" alt="The result: haircuts that suit you, with why and what to ask for">
  <img src="screenshots/colour-plan.png" width="250" alt="The result: your colour plan">
</p>
<p align="center">
  <img src="screenshots/message.png" width="250" alt="The result: a message for your stylist, ready to copy and send">
  <img src="screenshots/try-on.png" width="250" alt="The result: a ready-made prompt for an AI app, to see haircuts and hairstyles on your own photo">
</p>

The screenshots use made-up answers. The face in the measuring tool is a drawing.

## What you get

Pick answers about face shape, features, body shape, hair type, what bugs you about your hair, colour and day-to-day life. At the end you get:

- **The length that suits you** – worked out from your answers, with the length you want shown beside it
- **Cut ideas** – named haircuts from a library of 30, each with why it suits you, what to watch for and what to ask for. They always agree with the rest of your result
- **The details** – shape, fringe, parting, finish and volume
- **Your colour plan** – what it takes to get from the colour you have to the colour you want, with placement, grey and upkeep checked against each other
- **Message for your stylist** – ready to copy and send, with a short version to say on the phone
- **See it on you first** – a ready-made prompt for an AI app. Your results are the frame, and the AI finds current and past haircuts and hairstyles that fit it, shown on your own photo
- **Steer clear of** – what works against your answers
- **Sensory needs and allergies** – reasonable adjustments to ask for, with space to say it in your own words

## How to use it

Download `index.html` and open it in any web browser, on a phone or a computer. That one file is the whole app.

- Choose the topics you want, then tap through the questions. Some questions only show after certain answers.
- Skip anything you are not sure about. You can go back later and answer only the ones you skipped.
- Not sure of your face shape? Measure it on a photo: you move the guides, and the quiz works out the shape. The photo stays on your device.
- Colour is picked on a colour wheel: how dark, then which tone. Tap a pick again to undo it.
- On the summary, copy the **Message for your stylist** and text or email it before you go, or show it on your phone.
- To see ideas on yourself first, copy the prompt under **See it on you first** into an AI app that can edit photos, and add your own photo. Try more than one AI app: each one draws it differently.
- Use **Copy everything as text** or **Save as a file** to keep the whole summary.

## Android app

`android/Hair-consultation-quiz.apk` is the same quiz as an Android app (version 2.6, for Android 6 or newer).

- It asks for no permissions and has no internet access.
- It is not on the Play Store. Download the file on your phone, open it, and allow the install when Android asks.
- The source is in the `android` folder. `android/build.sh` builds it with plain command-line tools and your own signing key.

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

## Font

The quiz is set in [Lexend](https://github.com/googlefonts/lexend), which is used under the SIL Open Font License 1.1. The licence is in `LICENSE-Lexend.txt`.
