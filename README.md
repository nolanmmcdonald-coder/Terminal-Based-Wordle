# Terminal Based Wordle

A simple terminal-based Wordle game built with Java. The game uses an API to load 5-letter words and lets the player guess the hidden word in 6 attempts.

## Features

- Terminal-based gameplay
- Random 5-letter word selection
- Word list loaded from an API
- 6 guesses per game
- Feedback after each guess
- Input validation for 5-letter guesses

## Feedback Key

- `G` = correct letter in the correct position
- `Y` = correct letter in the word, but wrong position
- `_` = letter is not in the word

Example:

```text
Answer: plant
Guess:  plate
Result: GGG__