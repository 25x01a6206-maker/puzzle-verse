package model;

import java.util.HashSet;

/**
 * Stores player profile details, total score, solved puzzle IDs, and
 * puzzle IDs where a hint was viewed.
 *
 * HashSet is used so duplicate puzzle scoring is prevented efficiently in O(1)
 * average time, and hint penalties persist even if a player retries a puzzle.
 */
public class Player {
    private final String name;
    private final String country;
    private int totalScore;
    private final HashSet<String> solvedPuzzleIds;
    private final HashSet<String> hintedPuzzleIds;

    public Player(String name, String country) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be empty.");
        }
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be empty.");
        }
        this.name = name.trim();
        this.country = country.trim();
        this.totalScore = 0;
        this.solvedPuzzleIds = new HashSet<String>();
        this.hintedPuzzleIds = new HashSet<String>();
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getSolvedCount() {
        return solvedPuzzleIds.size();
    }

    public boolean hasSolved(String puzzleId) {
        return solvedPuzzleIds.contains(puzzleId);
    }

    public boolean hasUsedHint(String puzzleId) {
        return hintedPuzzleIds.contains(puzzleId);
    }

    public void markHintUsed(String puzzleId) {
        if (!solvedPuzzleIds.contains(puzzleId)) {
            hintedPuzzleIds.add(puzzleId);
        }
    }

    /**
     * Records a solved puzzle and adds points only if it has not been solved before.
     *
     * @return true if points were awarded, false if this puzzle was already solved.
     */
    public boolean recordSolvedPuzzle(String puzzleId, int points) {
        if (solvedPuzzleIds.contains(puzzleId)) {
            return false;
        }
        solvedPuzzleIds.add(puzzleId);
        totalScore += points;
        return true;
    }

    public HashSet<String> getSolvedPuzzleIds() {
        return new HashSet<String>(solvedPuzzleIds);
    }
}
