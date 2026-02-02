# Table Games - CLI

Console-based Java table games simulator creative project.  
This is the original, command-line version of the Table Games project which was created first.  
For the web-based fullstack version, see: https://github.com/cwordeke/Table-Games-Simulator

## Features
- Play Blackjack from the terminal
- Play a dice-based table game
- Track player stats and chip balance with `UserProfile`
- More games and features will be added

---

## Purpose

This project was built to practice:
- Object-oriented design in Java
- Game logic and state management
- User input handling in a CLI environment
- Structuring code for future expansion
- Backbone for a fullstack website


---

## Project Structure
```
Card Games/
├─ src/
│ ├─ Blackjack.java
│ ├─ Dice.java
│ ├─ Main.java
│ └─ UserProfile.java
├─ out/
├─ .gitignore
└─ Card Games.iml
```

---

## Requirements
- Java 11 or later installed

## Build & run

From the project root run:

```bash
# compile all java files into an out/ folder
javac -d out src/*.java

# run the Main class
java -cp out Main
```

## Usage

1. Run the program

2. The main menu will show available games

3. Enter the number or name for the game you want

4. Follow prompts to place bets and play

5. After each round you can check your profile for updated stats

---

## Notes

- This repo is the CLI version
- The web-based Spring + HTML/CSS rewrite is at: https://github.com/cwordeke/Table-Games-Simulator


