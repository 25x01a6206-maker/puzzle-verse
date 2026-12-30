package model;

/**
 * Defines puzzle difficulty levels and their base point values.
 * Using a hint reduces every base score by exactly half.
 */
public enum Difficulty {
    EASY("Easy", 10),
    MEDIUM("Medium", 20),
    HARD("Hard", 30);

    private final String displayName;
    private final int basePoints;

    Difficulty(String displayName, int basePoints) {
        this.displayName = displayName;
        this.basePoints = basePoints;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getBasePoints() {
        return basePoints;
    }

    public int getHintPoints() {
        return basePoints / 2;
    }
}
