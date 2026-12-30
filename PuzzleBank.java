package data;

import java.util.ArrayList;
import model.Difficulty;
import model.Puzzle;
import model.PuzzleCategory;

/**
 * Provides the built-in collection of Riddle, Math, Word, and Logic puzzles
 * stored in an ArrayList.
 */
public class PuzzleBank {
    private final ArrayList<Puzzle> puzzles;

    public PuzzleBank() {
        this.puzzles = new ArrayList<Puzzle>();
        loadDefaultPuzzles();
    }

    private void loadDefaultPuzzles() {
        // --- RIDDLE PUZZLES ---
        puzzles.add(new Puzzle(
                "R1",
                PuzzleCategory.RIDDLE,
                Difficulty.EASY,
                "I speak without a mouth and hear without ears. I have no body, but I come alive with wind. What am I?",
                "Echo",
                "You often hear me repeat your voice inside a cave or valley.",
                "an echo"
        ));
        puzzles.add(new Puzzle(
                "R2",
                PuzzleCategory.RIDDLE,
                Difficulty.EASY,
                "I have cities, but no houses. I have mountains, but no trees. I have water, but no fish. What am I?",
                "Map",
                "Travelers use me to find directions and locations.",
                "a map"
        ));
        puzzles.add(new Puzzle(
                "R3",
                PuzzleCategory.RIDDLE,
                Difficulty.MEDIUM,
                "The more you take, the more you leave behind. What am I?",
                "Footsteps",
                "You make these every time you walk on sand or mud.",
                "footstep", "steps"
        ));
        puzzles.add(new Puzzle(
                "R4",
                PuzzleCategory.RIDDLE,
                Difficulty.HARD,
                "I have keys that open no locks, space but no room, and you can enter but cannot go outside. What am I?",
                "Keyboard",
                "You are probably typing on me right now.",
                "a keyboard"
        ));

        // --- MATH PUZZLES ---
        puzzles.add(new Puzzle(
                "M1",
                PuzzleCategory.MATH,
                Difficulty.EASY,
                "What is the next number in the series: 2, 6, 12, 20, 30, ___?",
                "42",
                "Look at the differences between consecutive numbers: +4, +6, +8, +10..."
        ));
        puzzles.add(new Puzzle(
                "M2",
                PuzzleCategory.MATH,
                Difficulty.EASY,
                "If 5 notebooks cost 100 rupees, how much do 8 notebooks cost (in rupees)?",
                "160",
                "First find the price of 1 notebook, then multiply by 8.",
                "160 rupees", "rs 160"
        ));
        puzzles.add(new Puzzle(
                "M3",
                PuzzleCategory.MATH,
                Difficulty.MEDIUM,
                "A number multiplied by 3 and then increased by 7 equals 40. What is the number?",
                "11",
                "Subtract 7 from 40 first, then divide the result by 3."
        ));
        puzzles.add(new Puzzle(
                "M4",
                PuzzleCategory.MATH,
                Difficulty.HARD,
                "What is the smallest positive integer divisible by 2, 3, 4, 5, and 6?",
                "60",
                "Find the Least Common Multiple (LCM) of 4, 5, and 6."
        ));

        // --- WORD PUZZLES ---
        puzzles.add(new Puzzle(
                "W1",
                PuzzleCategory.WORD,
                Difficulty.EASY,
                "Unscramble the letters 'AVJA' to form a popular programming language.",
                "Java",
                "This very project is written in it!"
        ));
        puzzles.add(new Puzzle(
                "W2",
                PuzzleCategory.WORD,
                Difficulty.EASY,
                "What 5-letter word becomes shorter when you add two letters to it?",
                "Short",
                "Read the question literally—add 'e' and 'r' to the word."
        ));
        puzzles.add(new Puzzle(
                "W3",
                PuzzleCategory.WORD,
                Difficulty.MEDIUM,
                "Unscramble the letters 'RCETNPYION' to form a key Cyber Security term.",
                "Encryption",
                "It converts readable data into secret code to protect it."
        ));
        puzzles.add(new Puzzle(
                "W4",
                PuzzleCategory.WORD,
                Difficulty.HARD,
                "What is the term for a word, phrase, or number (like 'madam' or '121') that reads the same forwards and backwards?",
                "Palindrome",
                "It starts with 'P' and ends with 'e' (10 letters).",
                "a palindrome"
        ));

        // --- LOGIC PUZZLES ---
        puzzles.add(new Puzzle(
                "L1",
                PuzzleCategory.LOGIC,
                Difficulty.EASY,
                "You pass the person in 2nd place during a race. What place are you in now? (Answer like '1st', '2nd', or '3rd')",
                "2nd",
                "You took the spot of the person you overtook—not the leader's spot.",
                "second", "2", "2nd place", "second place"
        ));
        puzzles.add(new Puzzle(
                "L2",
                PuzzleCategory.LOGIC,
                Difficulty.EASY,
                "A farmer has 17 sheep. All but 9 run away. How many sheep are left?",
                "9",
                "Pay close attention to the phrase 'all but 9'.",
                "nine", "9 sheep"
        ));
        puzzles.add(new Puzzle(
                "L3",
                PuzzleCategory.LOGIC,
                Difficulty.MEDIUM,
                "Which letter completes the sequence: O, T, T, F, F, S, S, E, ___?",
                "N",
                "Each letter is the first letter of counting numbers: One, Two, Three..."
        ));
        puzzles.add(new Puzzle(
                "L4",
                PuzzleCategory.LOGIC,
                Difficulty.HARD,
                "Three switches outside a closed room control three light bulbs inside. You may enter the room only once. What sense besides sight helps you identify which switch controls a bulb that is currently OFF?",
                "Touch",
                "Turn one switch on for a few minutes, then turn it off before entering.",
                "heat", "temperature", "feel", "feeling", "warmth"
        ));
    }

    public ArrayList<Puzzle> getAllPuzzles() {
        return new ArrayList<Puzzle>(puzzles);
    }

    public ArrayList<Puzzle> getPuzzlesByCategory(PuzzleCategory category) {
        ArrayList<Puzzle> filtered = new ArrayList<Puzzle>();
        for (Puzzle puzzle : puzzles) {
            if (puzzle.getCategory() == category) {
                filtered.add(puzzle);
            }
        }
        return filtered;
    }

    public int getTotalPuzzleCount() {
        return puzzles.size();
    }
}
