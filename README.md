# Number Guessing Game

A console-based **Number Guessing Game** built in Java (with a Python version included) where the computer generates a secret number and guides the player with hints until they guess it or run out of attempts.

## Features
* **Random Number Generation:** Picks a secret target number based on the chosen difficulty range.
* **Difficulty Levels & Attempt Limits:**
  * **Easy:** Numbers `1 – 50` (10 attempts)
  * **Medium:** Numbers `1 – 100` (7 attempts)
  * **Hard:** Numbers `1 – 500` (9 attempts)
* **Interactive Hints:** Gives `"Too High!"` or `"Too Low!"` feedback after every guess.
* **Attempt Tracking:** Counts valid guesses and displays the total attempts upon winning.
* **Input Validation:** Handles invalid, non-numeric entries without crashing or wasting an attempt.

## Project Structure
```text
├── src/
│   ├── NumberGuessingGame.java   # Java implementation
│   └── guessing_game.py          # Python implementation
└── README.md
```

## How to Run

### Java Version
1. Navigate to the `src` folder:
   ```bash
   cd src
   ```
2. Compile the program:
   ```bash
   javac NumberGuessingGame.java
   ```
3. Run the game:
   ```bash
   java NumberGuessingGame
   ```

### Python Version
```bash
python src/guessing_game.py
```
