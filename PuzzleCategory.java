package model;

/**
 * Represents the four puzzle categories supported by Puzzle Verse.
 */
public enum PuzzleCategory {
    RIDDLE("Riddle"),
    MATH("Math"),
    WORD("Word"),
    LOGIC("Logic");

    private final String displayName;

    PuzzleCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
