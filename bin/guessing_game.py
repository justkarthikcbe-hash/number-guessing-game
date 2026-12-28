import random

def play_guessing_game():
    print("--- Welcome to the Number Guessing Game! ---")
    
    # Step 5: Difficulty Levels with custom ranges and attempt limits
    while True:
        print("\nChoose a difficulty level:")
        print("1. Easy (1 to 50, 10 attempts)")
        print("2. Medium (1 to 100, 7 attempts)")
        print("3. Hard (1 to 500, 9 attempts)")
        
        choice = input("Enter 1, 2, or 3: ").strip()
        
        if choice == '1':
            max_num, max_attempts = 50, 10
            break
        elif choice == '2':
            max_num, max_attempts = 100, 7
            break
        elif choice == '3':
            max_num, max_attempts = 500, 9
            break
        else:
            print("Invalid choice. Please type 1, 2, or 3.")

    # Step 1: Pick a random number using random.randint
    secret_number = random.randint(1, max_num)
    attempts = 0
    
    print(f"\nI have picked a number between 1 and {max_num}.")
    print(f"You have {max_attempts} attempts to guess it!\n")

    # Step 2: Loop until the player guesses it or runs out of attempts
    while attempts < max_attempts:
        # Step 4: Handle non-number input without crashing
        try:
            guess = int(input(f"Attempt {attempts + 1}/{max_attempts} - Enter your guess: "))
        except ValueError:
            print("That is not a valid number! Please enter digits only.\n")
            continue

        # Step 3: Count valid attempts
        attempts += 1

        if guess < secret_number:
            print("Too Low!\n")
        elif guess > secret_number:
            print("Too High!\n")
        else:
            print(f"Congratulations! You guessed {secret_number} in {attempts} attempts!")
            return

    # If the loop ends without returning, the player ran out of attempts
    print(f"Game Over! You ran out of attempts. The number was {secret_number}.")

# Run the game
if __name__ == "__main__":
    play_guessing_game()
