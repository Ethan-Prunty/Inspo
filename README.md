# Inspo
<details>
  <summary>View app screenshot</summary>
<img src="docs/screenshots/mainScreen.png" width="256" alt="The Inspo Homescreen">
</details>
Inspo is a free, minimal Android app for artists and creatives. Whenever you're feeling stuck, or perhaps just want a fun prompt, you can open the app, and instantly have a one-word creative prompt. Inspo is minimal by design - the goal isn't for you to spend time in the app, but rather out if it, making art and doing the things that you love. It's also been coded completely by me; no code in this project was AI-generated (which explains why it's so bad (>_<)). It has only one screen, with two colors.

## Controls
Inspo has only three controls: tap to reroll the prompt, double tap to open project on GitHub, and long-press on the current prompt to open a prefilled issue to add a new word.

## Contributing
Contributions are welcome in the form of new words for prompts. These may be in the form of a PR to the prompts file (`app/src/main/assets/prompts.txt`), or an issue. There is a [prefilled issue template](https://github.com/Ethan-Prunty/Inspo/issues/new?template=1-suggest-words.yml) for suggesting new words. There should be one word per line, no commas separating them. The criteria for a prompt are as follows:
1. It should be exactly one word long.
2. It should be clean/SFW.
3. It should be vague enough to allow for artistic license.
4. It should be suggested by a real person. No AI wordlist slop, please.

## Philosophy
Inspo is meant to be minimal and privacy-focused. It's completely offline, and doesn't collect your data. Fun fact: Inspo randomly selects the daily prompt by hashing the current date. So someone running the same version of the app will get the same prompt as you for that day. The random rerolls are seeded in a similar way, so everybody gets the same sequence of "random" prompts for that day.

## Attribution
The app icon was graciously provided by [iconmonstr](https://iconmonstr.com/).
