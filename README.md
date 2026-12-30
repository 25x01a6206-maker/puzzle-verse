# Puzzle Verse – Global Puzzle Challenge Platform

A console-based Java application built for the **Project-Based Learning (PBL)** program that brings together players from around the world to solve **Riddle, Math, Word, and Logic** puzzles, earn difficulty-based points, use smart hints, and compete on global and country-wise leaderboards.

---

## Project Information

| Field | Details |
| --- | --- |
| **Project Title** | Puzzle Verse – Global Puzzle Challenge Platform |
| **Developer** | B. Swathi |
| **Roll Number** | 25X01A6206 |
| **Department** | CSE (Cyber Security) |
| **College** | Narsimha Reddy Engineering College |
| **Academic Year** | 2026–27 |
| **Language** | Java (JDK 11 or above) |

---

## Project Introduction

**Puzzle Verse** is an interactive, menu-driven Java application designed to demonstrate how core **Java Collections Framework** data structures and **Object-Oriented Programming (OOP)** principles work together in a real-world challenge platform.

Players register with their name and country, pick puzzles across four engaging categories, request optional hints when stuck, and watch their scores automatically update on both the **Global Player Leaderboard** and the **Country-Wise Scoreboard**.

---

## Objectives

1. Design a clean, modular Java console application using OOP principles (encapsulation, separation of concerns, enums, and defensive copying).
2. Apply core Java Collections (`ArrayList`, `LinkedHashMap`, `HashSet`, and `TreeMap`) to solve practical data-management problems.
3. Implement fair scoring mechanics including difficulty tiers, a 50% hint penalty, and strict prevention of repeated puzzle scoring.
4. Provide instant, case-insensitive answer verification and real-time global and country-wise rankings.
5. Maintain a beginner-friendly, well-documented repository ready for academic PBL evaluation.

---

## Key Features

1. **Player Registration & Profile Switching** – Register multiple players with name and country, or switch between existing profiles at any time.
2. **Four Puzzle Categories** – Solve 16 curated puzzles across **Riddle**, **Math**, **Word**, and **Logic**.
3. **Automatic Answer Checking** – Validates answers automatically (case-insensitive, trims extra spaces, strips trailing punctuation, and accepts common aliases such as `"an echo"` or `"echo"`).
4. **Hint System (Half-Point Rule)** – Typing `hint` reveals a helpful clue and reduces the puzzle's maximum score by **50%**.
5. **Difficulty-Based Scoring** – Awards points based on **Easy**, **Medium**, and **Hard** difficulty tiers.
6. **Prevention of Repeated Puzzle Scoring** – Tracks solved puzzle IDs per player using a `HashSet` so solving the same puzzle twice never awards extra points.
7. **Global Player Leaderboard** – Ranks all players from highest to lowest score (tie-breaking by puzzles solved, then name).
8. **Country-Wise Score Calculation** – Aggregates total scores and player counts by country in alphabetical order using a `TreeMap`.

---

## Scoring System

| Difficulty | Full Score (No Hint) | With Hint (50% Reduction) |
| --- | :---: | :---: |
| **Easy** | 10 pts | 5 pts |
| **Medium** | 20 pts | 10 pts |
| **Hard** | 30 pts | 15 pts |

> **Note:** If a player requests a hint, exits the puzzle, and returns later, the hint reduction remains active because hinted puzzle IDs are stored in the player's `HashSet`.

---

## Technologies & Java Collections Used

- **Java (JDK 11 or above)**
- **Java Collections Framework**

| Collection | Where It Is Used | Purpose |
| --- | --- | --- |
| **`ArrayList`** | `PuzzleBank`, `Puzzle`, `PuzzleGameService` | Stores the full list of puzzles, category-filtered puzzle lists, accepted answer aliases, and the sorted leaderboard list. |
| **`LinkedHashMap`** | `PuzzleGameService` | Maps normalized player names to `Player` objects while preserving registration order, and keeps the category menu in fixed order (`1–4`). |
| **`HashSet`** | `Player` | Stores solved puzzle IDs (preventing repeated scoring in *O(1)* average time) and hinted puzzle IDs (enforcing persistent hint penalties). |
| **`TreeMap`** | `PuzzleGameService` | Stores and computes country-wise total scores and player counts sorted alphabetically (`A–Z`, case-insensitive). |

---

## Folder Structure

```text
PuzzleVerse/
├── .gitignore                      # Ignores compiled .class files, build dirs, and IDE metadata
├── README.md                       # Complete project documentation
├── docs/
│   └── GITHUB_UPLOAD_GUIDE.md      # Step-by-step GitHub publishing & PBL report guide
├── src/
│   ├── Main.java                   # Interactive console UI and menu controller
│   ├── WebServer.java              # Built-in JDK 11 HTTP server for localhost web UI
│   ├── model/
│   │   ├── PuzzleCategory.java     # Enum: RIDDLE, MATH, WORD, LOGIC
│   │   ├── Difficulty.java         # Enum: EASY (10), MEDIUM (20), HARD (30)
│   │   ├── Puzzle.java             # Puzzle entity with automatic answer checker
│   │   └── Player.java             # Player profile with HashSet tracking
│   ├── data/
│   │   └── PuzzleBank.java         # Built-in bank of 16 puzzles stored in ArrayList
│   └── service/
│       └── PuzzleGameService.java  # Core logic: registration, scoring, leaderboard, country totals
└── web/
    ├── index.html                  # Browser interface layout
    ├── styles.css                  # Responsive UI styling
    └── app.js                      # Interactive puzzle logic & live collections inspector
```

---

## Installation & Execution

### Prerequisites

- **Java Development Kit (JDK) 11 or higher** installed and added to your system `PATH`.
- Check your installation by running:

```bash
java -version
javac -version
```

> If `java` or `javac` is not recognized, download an LTS JDK (such as **JDK 17** or **JDK 21**) from [Adoptium (Eclipse Temurin)](https://adoptium.net/) or [Oracle](https://www.oracle.com/java/technologies/downloads/).

### Option 1: Run from Command Line (Windows PowerShell / CMD / Linux / macOS)

1. Open a terminal inside the `PuzzleVerse` project folder.
2. Compile all Java source files into the `out/` directory:

```bash
javac -d out -sourcepath src src/Main.java
```

3. Run the console application:

```bash
java -cp out Main
```

### Option 2: Run the Web Interface on Localhost

Using **Java (JDK 11+)** — zero external dependencies:

```bash
javac -d out -sourcepath src src/WebServer.java
java -cp out WebServer
```

Or using **Python 3** (if Java is not installed yet):

```bash
python -m http.server 8080 --directory web
```

Then open **[http://localhost:8080](http://localhost:8080)** in your browser.

### Option 3: Run in an IDE

- **VS Code:** Install the *Extension Pack for Java*, open the `PuzzleVerse` folder, open `src/Main.java`, and click **Run**.
- **IntelliJ IDEA:** Open the `PuzzleVerse` folder, mark `src` as **Sources Root**, open `Main.java`, and click the green **Run** button.
- **Eclipse:** Choose **File → Open Projects from File System**, select `PuzzleVerse`, ensure `src` is on the build path, then right-click `Main.java` → **Run As → Java Application**.

---

## Sample Console Outputs

### 1. Banner, Main Menu & Player Registration

```text
==============================================================
        PUZZLE VERSE - GLOBAL PUZZLE CHALLENGE PLATFORM
      Riddles | Math | Word | Logic  |  Global Leaderboard
==============================================================
Scoring: Easy = 10 pts | Medium = 20 pts | Hard = 30 pts
Note   : Using a hint reduces the puzzle's points by 50%.
==============================================================

--------------------------------------------------------------
Active Player: None (Please register a player to start)
--------------------------------------------------------------
1. Register New Player
2. Switch Active Player
3. Solve a Puzzle
4. View Global Player Leaderboard
5. View Country-Wise Scores
6. View Registered Players (Registration Order)
7. Exit
--------------------------------------------------------------
Enter your choice (1-7): 1

--- Player Registration ---
Enter player name: Swathi
Enter country    : India

[OK] Welcome, Swathi from India! You are now the active player.
```

### 2. Solving a Puzzle Without a Hint (Full Score)

```text
==============================================================
Puzzle [R1] | Category: Riddle | Difficulty: Easy
==============================================================
Question: I speak without a mouth and hear without ears. I have no body, but I come alive with wind. What am I?
Points  : 10 pts (Using a hint reduces this to 5 pts)
Commands: Type 'hint' for a hint | Type 'back' to return
--------------------------------------------------------------
Your answer: Echo

[CORRECT!] Great job, Swathi!
Points Earned: 10 pts (Full score - no hint used!)
Updated Total Score: 10 pts
```

### 3. Solving a Puzzle With a Hint (50% Point Reduction)

```text
==============================================================
Puzzle [R3] | Category: Riddle | Difficulty: Medium
==============================================================
Question: The more you take, the more you leave behind. What am I?
Points  : 20 pts (Using a hint reduces this to 10 pts)
Commands: Type 'hint' for a hint | Type 'back' to return
--------------------------------------------------------------
Your answer: hint
[HINT] You make these every time you walk on sand or mud.
       Hint applied! Maximum score for this puzzle is now 10 pts (half of 20 pts).
Your answer: footsteps

[CORRECT!] Great job, Swathi!
Points Earned: 10 pts (50% hint reduction applied)
Updated Total Score: 20 pts
```

### 4. Prevention of Repeated Puzzle Scoring

```text
==============================================================
Puzzle [R1] | Category: Riddle | Difficulty: Easy
==============================================================
Question: I speak without a mouth and hear without ears. I have no body, but I come alive with wind. What am I?
Answer  : Echo

[INFO] You have already solved this puzzle.
       Repeated puzzle scoring is prevented (0 points awarded).
```

### 5. Global Player Leaderboard

```text
==============================================================
                  GLOBAL PLAYER LEADERBOARD
==============================================================
Rank   Player Name          Country            Solved   Score   
--------------------------------------------------------------
1      Swathi               India              3        40      
2      Emma                 USA                1        20      
3      Arjun                India              1        10      
==============================================================
```

### 6. Country-Wise Scores (Sorted A–Z via `TreeMap`)

```text
==============================================================
             COUNTRY-WISE SCORES (Sorted A-Z)
==============================================================
Country                Players      Total Score 
--------------------------------------------------------------
India                  2            50          
USA                    1            20          
==============================================================
```

---

## Uploading to GitHub & PBL Report Submission

For complete, beginner-friendly instructions—from creating your GitHub account to publishing this repository and copying the URL into your college PBL report—see [docs/GITHUB_UPLOAD_GUIDE.md](docs/GITHUB_UPLOAD_GUIDE.md).

---

## Future Enhancements

- Persist players and scores to a file (JSON/CSV) or database (MySQL/SQLite).
- Add a timed challenge mode with bonus points for fast answers.
- Allow faculty/admins to add custom puzzles from an external file.
- Build a graphical user interface using JavaFX or a web frontend with Spring Boot.

---

## Academic Credit

Developed as a **Java Project-Based Learning (PBL)** submission by **B. Swathi (25X01A6206)**, Department of **CSE (Cyber Security)**, **Narsimha Reddy Engineering College**, Academic Year **2026–27**.
