package model;

import java.util.ArrayList;

/**
 * Represents a single puzzle with its category, difficulty, prompt,
 * accepted answers, and hint text.
 */
public class Puzzle {
    private final String id;
    private final PuzzleCategory category;
    private final Difficulty difficulty;
    private final String question;
    private final String displayAnswer;
    private final ArrayList<String> acceptedAnswers;
    private final String hint;

    public Puzzle(String id,
                  PuzzleCategory category,
                  Difficulty difficulty,
                  String question,
                  String displayAnswer,
                  String hint,
                  String... aliases) {
        this.id = id;
        this.category = category;
        this.difficulty = difficulty;
        this.question = question;
        this.displayAnswer = displayAnswer;
        this.hint = hint;
        this.acceptedAnswers = new ArrayList<String>();
        this.acceptedAnswers.add(normalize(displayAnswer));
        if (aliases != null) {
            for (String alias : aliases) {
                if (alias != null && !alias.trim().isEmpty()) {
                    this.acceptedAnswers.add(normalize(alias));
                }
            }
        }
    }

    public String getId() {
        return id;
    }

    public PuzzleCategory getCategory() {
        return category;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public String getQuestion() {
        return question;
    }

    public String getDisplayAnswer() {
        return displayAnswer;
    }

    public String getHint() {
        return hint;
    }

    public int getBasePoints() {
        return difficulty.getBasePoints();
    }

    public int getHintPoints() {
        return difficulty.getHintPoints();
    }

    /**
     * Automatically checks whether the user's answer matches the correct answer
     * or any accepted variation (case-insensitive, ignoring extra spaces and
     * trailing punctuation).
     */
    public boolean checkAnswer(String userInput) {
        if (userInput == null || userInput.trim().isEmpty()) {
            return false;
        }
        String normalizedInput = normalize(userInput);
        return acceptedAnswers.contains(normalizedInput);
    }

    private String normalize(String text) {
        return text.trim()
                .toLowerCase()
                .replaceAll("[.!?]+$", "")
                .replaceAll("\\s+", " ");
    }
}
