package service;

import data.PuzzleBank;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import model.Player;
import model.Puzzle;
import model.PuzzleCategory;

/**
 * Core service class managing players, puzzles, hints, scoring rules,
 * leaderboards, and country-wise score calculations.
 *
 * Java Collections used:
 * - ArrayList     : Stores puzzles, filtered category lists, and sorted leaderboard.
 * - LinkedHashMap : Preserves player registration order and category menu order.
 * - HashSet       : (Inside Player) Tracks solved and hinted puzzles to avoid repeat scoring.
 * - TreeMap       : Stores country-wise scores and player counts in alphabetical order.
 */
public class PuzzleGameService {

    public enum AttemptStatus {
        CORRECT,
        WRONG,
        ALREADY_SOLVED
    }

    public static class AttemptResult {
        private final AttemptStatus status;
        private final int pointsAwarded;
        private final boolean hintUsed;

        public AttemptResult(AttemptStatus status, int pointsAwarded, boolean hintUsed) {
            this.status = status;
            this.pointsAwarded = pointsAwarded;
            this.hintUsed = hintUsed;
        }

        public AttemptStatus getStatus() {
            return status;
        }

        public int getPointsAwarded() {
            return pointsAwarded;
        }

        public boolean isHintUsed() {
            return hintUsed;
        }
    }

    private final PuzzleBank puzzleBank;
    private final LinkedHashMap<String, Player> players;
    private final LinkedHashMap<Integer, PuzzleCategory> categoryMenu;
    private Player activePlayer;

    public PuzzleGameService() {
        this.puzzleBank = new PuzzleBank();
        this.players = new LinkedHashMap<String, Player>();
        this.categoryMenu = new LinkedHashMap<Integer, PuzzleCategory>();
        this.activePlayer = null;
        initializeCategoryMenu();
    }

    private void initializeCategoryMenu() {
        categoryMenu.put(1, PuzzleCategory.RIDDLE);
        categoryMenu.put(2, PuzzleCategory.MATH);
        categoryMenu.put(3, PuzzleCategory.WORD);
        categoryMenu.put(4, PuzzleCategory.LOGIC);
    }

    /**
     * Registers a new player and sets them as the active player.
     *
     * @return true if registration succeeds; false if the player name already exists.
     */
    public boolean registerPlayer(String name, String country) {
        String cleanName = name.trim();
        String cleanCountry = formatCountry(country.trim());
        String key = cleanName.toLowerCase();

        if (players.containsKey(key)) {
            return false;
        }

        Player newPlayer = new Player(cleanName, cleanCountry);
        players.put(key, newPlayer);
        activePlayer = newPlayer;
        return true;
    }

    /**
     * Switches the active player to an already registered player by name.
     *
     * @return the switched Player, or null if not found.
     */
    public Player switchPlayer(String name) {
        if (name == null) {
            return null;
        }
        String key = name.trim().toLowerCase();
        Player found = players.get(key);
        if (found != null) {
            activePlayer = found;
        }
        return found;
    }

    public boolean hasPlayers() {
        return !players.isEmpty();
    }

    public Player getActivePlayer() {
        return activePlayer;
    }

    public ArrayList<Player> getRegisteredPlayers() {
        return new ArrayList<Player>(players.values());
    }

    public LinkedHashMap<Integer, PuzzleCategory> getCategoryMenu() {
        return new LinkedHashMap<Integer, PuzzleCategory>(categoryMenu);
    }

    public ArrayList<Puzzle> getPuzzlesByCategory(PuzzleCategory category) {
        return puzzleBank.getPuzzlesByCategory(category);
    }

    public int getTotalPuzzleCount() {
        return puzzleBank.getTotalPuzzleCount();
    }

    /**
     * Reveals the hint for the given puzzle and marks that the active player
     * used a hint (reducing the puzzle's score by 50%).
     */
    public String useHint(Puzzle puzzle) {
        if (activePlayer != null) {
            activePlayer.markHintUsed(puzzle.getId());
        }
        return puzzle.getHint();
    }

    /**
     * Automatically checks the player's answer, enforces hint reduction,
     * and prevents repeated scoring for already-solved puzzles.
     */
    public AttemptResult submitAnswer(Puzzle puzzle, String userAnswer) {
        if (activePlayer == null) {
            throw new IllegalStateException("No active player selected.");
        }

        if (activePlayer.hasSolved(puzzle.getId())) {
            return new AttemptResult(
                    AttemptStatus.ALREADY_SOLVED,
                    0,
                    activePlayer.hasUsedHint(puzzle.getId())
            );
        }

        boolean hintUsed = activePlayer.hasUsedHint(puzzle.getId());
        if (puzzle.checkAnswer(userAnswer)) {
            int points = hintUsed ? puzzle.getHintPoints() : puzzle.getBasePoints();
            boolean recorded = activePlayer.recordSolvedPuzzle(puzzle.getId(), points);
            if (!recorded) {
                return new AttemptResult(AttemptStatus.ALREADY_SOLVED, 0, hintUsed);
            }
            return new AttemptResult(AttemptStatus.CORRECT, points, hintUsed);
        }

        return new AttemptResult(AttemptStatus.WRONG, 0, hintUsed);
    }

    /**
     * Returns all players sorted by highest score first, then by most puzzles
     * solved, and finally alphabetically by name.
     */
    public ArrayList<Player> getGlobalLeaderboard() {
        ArrayList<Player> leaderboard = new ArrayList<Player>(players.values());
        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player a, Player b) {
                int scoreDiff = Integer.compare(b.getTotalScore(), a.getTotalScore());
                if (scoreDiff != 0) {
                    return scoreDiff;
                }
                int solvedDiff = Integer.compare(b.getSolvedCount(), a.getSolvedCount());
                if (solvedDiff != 0) {
                    return solvedDiff;
                }
                return a.getName().compareToIgnoreCase(b.getName());
            }
        });
        return leaderboard;
    }

    /**
     * Calculates total combined scores per country using a TreeMap so countries
     * are automatically displayed in alphabetical order.
     */
    public TreeMap<String, Integer> getCountryWiseScores() {
        TreeMap<String, Integer> countryScores = new TreeMap<String, Integer>(String.CASE_INSENSITIVE_ORDER);
        for (Player player : players.values()) {
            String country = player.getCountry();
            int existing = countryScores.containsKey(country) ? countryScores.get(country) : 0;
            countryScores.put(country, existing + player.getTotalScore());
        }
        return countryScores;
    }

    /**
     * Counts registered players per country in alphabetical order using a TreeMap.
     */
    public TreeMap<String, Integer> getCountryPlayerCounts() {
        TreeMap<String, Integer> counts = new TreeMap<String, Integer>(String.CASE_INSENSITIVE_ORDER);
        for (Player player : players.values()) {
            String country = player.getCountry();
            int existing = counts.containsKey(country) ? counts.get(country) : 0;
            counts.put(country, existing + 1);
        }
        return counts;
    }

    /**
     * Formats country names cleanly: preserves acronyms like "USA" or "UK"
     * and capitalizes lowercase words like "india" -> "India".
     */
    private String formatCountry(String raw) {
        String[] words = raw.split("\\s+");
        StringBuilder formatted = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (i > 0) {
                formatted.append(" ");
            }
            if (word.equals(word.toUpperCase()) && word.length() <= 3) {
                formatted.append(word);
            } else {
                formatted.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    formatted.append(word.substring(1).toLowerCase());
                }
            }
        }
        return formatted.toString();
    }
}
