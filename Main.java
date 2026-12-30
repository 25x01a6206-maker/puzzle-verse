import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import model.Player;
import model.Puzzle;
import model.PuzzleCategory;
import service.PuzzleGameService;
import service.PuzzleGameService.AttemptResult;
import service.PuzzleGameService.AttemptStatus;

/**
 * Puzzle Verse - Global Puzzle Challenge Platform
 *
 * Console entry point providing player registration, puzzle solving with
 * hints and automatic checking, duplicate scoring prevention, global
 * leaderboard, and country-wise score calculation.
 *
 * Developer : B. Swathi (25X01A6206)
 * Department: CSE (Cyber Security)
 * College   : Narsimha Reddy Engineering College
 * Year      : 2026-27
 */
public class Main {
    private static final String LINE = "==============================================================";
    private static final String THIN_LINE = "--------------------------------------------------------------";

    private final PuzzleGameService gameService;
    private final Scanner scanner;

    public Main() {
        this.gameService = new PuzzleGameService();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    private void run() {
        printBanner();
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice (1-7): ");
            System.out.println();

            switch (choice) {
                case 1:
                    handleRegisterPlayer();
                    break;
                case 2:
                    handleSwitchPlayer();
                    break;
                case 3:
                    handleSolvePuzzle();
                    break;
                case 4:
                    displayGlobalLeaderboard();
                    break;
                case 5:
                    displayCountryWiseScores();
                    break;
                case 6:
                    displayRegisteredPlayers();
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for playing Puzzle Verse! Goodbye.");
                    break;
                default:
                    System.out.println("[!] Invalid option. Please enter a number between 1 and 7.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private void printBanner() {
        System.out.println(LINE);
        System.out.println("        PUZZLE VERSE - GLOBAL PUZZLE CHALLENGE PLATFORM");
        System.out.println("      Riddles | Math | Word | Logic  |  Global Leaderboard");
        System.out.println(LINE);
        System.out.println("Scoring: Easy = 10 pts | Medium = 20 pts | Hard = 30 pts");
        System.out.println("Note   : Using a hint reduces the puzzle's points by 50%.");
        System.out.println(LINE);
        System.out.println();
    }

    private void printMainMenu() {
        Player active = gameService.getActivePlayer();
        System.out.println(THIN_LINE);
        if (active != null) {
            System.out.printf("Active Player: %s (%s) | Score: %d | Solved: %d/%d%n",
                    active.getName(),
                    active.getCountry(),
                    active.getTotalScore(),
                    active.getSolvedCount(),
                    gameService.getTotalPuzzleCount());
        } else {
            System.out.println("Active Player: None (Please register a player to start)");
        }
        System.out.println(THIN_LINE);
        System.out.println("1. Register New Player");
        System.out.println("2. Switch Active Player");
        System.out.println("3. Solve a Puzzle");
        System.out.println("4. View Global Player Leaderboard");
        System.out.println("5. View Country-Wise Scores");
        System.out.println("6. View Registered Players (Registration Order)");
        System.out.println("7. Exit");
        System.out.println(THIN_LINE);
    }

    private void handleRegisterPlayer() {
        System.out.println("--- Player Registration ---");
        String name = readNonEmptyLine("Enter player name: ");
        String country = readNonEmptyLine("Enter country    : ");

        if (gameService.registerPlayer(name, country)) {
            Player active = gameService.getActivePlayer();
            System.out.printf("%n[OK] Welcome, %s from %s! You are now the active player.%n",
                    active.getName(), active.getCountry());
        } else {
            System.out.printf("%n[!] Player '%s' is already registered.%n", name);
            System.out.println("    Use Option 2 (Switch Active Player) to continue with that profile.");
        }
    }

    private void handleSwitchPlayer() {
        if (!gameService.hasPlayers()) {
            System.out.println("[!] No players registered yet. Please choose Option 1 first.");
            return;
        }

        displayRegisteredPlayers();
        String name = readNonEmptyLine("Enter the name of the player to switch to: ");
        Player switched = gameService.switchPlayer(name);
        if (switched != null) {
            System.out.printf("[OK] Switched active player to %s (%s) - Score: %d.%n",
                    switched.getName(), switched.getCountry(), switched.getTotalScore());
        } else {
            System.out.printf("[!] No registered player found with the name '%s'.%n", name);
        }
    }

    private void handleSolvePuzzle() {
        Player active = gameService.getActivePlayer();
        if (active == null) {
            System.out.println("[!] Please register a player first (Option 1) before solving puzzles.");
            return;
        }

        LinkedHashMap<Integer, PuzzleCategory> categories = gameService.getCategoryMenu();
        System.out.println("--- Select Puzzle Category ---");
        for (Map.Entry<Integer, PuzzleCategory> entry : categories.entrySet()) {
            System.out.printf("%d. %s%n", entry.getKey(), entry.getValue().getDisplayName());
        }
        System.out.println("0. Back to Main Menu");

        int categoryChoice = readInt("Choose category: ");
        if (categoryChoice == 0) {
            return;
        }

        PuzzleCategory selectedCategory = categories.get(categoryChoice);
        if (selectedCategory == null) {
            System.out.println("[!] Invalid category selection.");
            return;
        }

        ArrayList<Puzzle> puzzles = gameService.getPuzzlesByCategory(selectedCategory);
        System.out.println();
        System.out.printf("--- %s Puzzles ---%n", selectedCategory.getDisplayName());
        for (int i = 0; i < puzzles.size(); i++) {
            Puzzle p = puzzles.get(i);
            String status;
            if (active.hasSolved(p.getId())) {
                status = "[SOLVED]";
            } else if (active.hasUsedHint(p.getId())) {
                status = "[HINT USED - " + p.getHintPoints() + " pts]";
            } else {
                status = "[UNSOLVED - " + p.getBasePoints() + " pts]";
            }
            System.out.printf("%d. [%s] %-6s | %s%n",
                    i + 1, p.getId(), p.getDifficulty().getDisplayName(), status);
        }
        System.out.println("0. Back to Main Menu");

        int puzzleChoice = readInt("Select a puzzle number: ");
        if (puzzleChoice == 0) {
            return;
        }
        if (puzzleChoice < 1 || puzzleChoice > puzzles.size()) {
            System.out.println("[!] Invalid puzzle selection.");
            return;
        }

        Puzzle selectedPuzzle = puzzles.get(puzzleChoice - 1);
        playPuzzle(selectedPuzzle, active);
    }

    private void playPuzzle(Puzzle puzzle, Player player) {
        System.out.println();
        System.out.println(LINE);
        System.out.printf("Puzzle [%s] | Category: %s | Difficulty: %s%n",
                puzzle.getId(),
                puzzle.getCategory().getDisplayName(),
                puzzle.getDifficulty().getDisplayName());
        System.out.println(LINE);

        if (player.hasSolved(puzzle.getId())) {
            System.out.println("Question: " + puzzle.getQuestion());
            System.out.println("Answer  : " + puzzle.getDisplayAnswer());
            System.out.println();
            System.out.println("[INFO] You have already solved this puzzle.");
            System.out.println("       Repeated puzzle scoring is prevented (0 points awarded).");
            return;
        }

        int currentPoints = player.hasUsedHint(puzzle.getId())
                ? puzzle.getHintPoints()
                : puzzle.getBasePoints();

        System.out.println("Question: " + puzzle.getQuestion());
        System.out.printf("Points  : %d pts (Using a hint reduces this to %d pts)%n",
                currentPoints, puzzle.getHintPoints());
        System.out.println("Commands: Type 'hint' for a hint | Type 'back' to return");
        System.out.println(THIN_LINE);

        while (true) {
            System.out.print("Your answer: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("[!] Please type an answer, 'hint', or 'back'.");
                continue;
            }

            if (input.equalsIgnoreCase("back")) {
                System.out.println("Returning to main menu.");
                return;
            }

            if (input.equalsIgnoreCase("hint")) {
                boolean alreadyHinted = player.hasUsedHint(puzzle.getId());
                String hintText = gameService.useHint(puzzle);
                System.out.println("[HINT] " + hintText);
                if (!alreadyHinted) {
                    System.out.printf("       Hint applied! Maximum score for this puzzle is now %d pts (half of %d pts).%n",
                            puzzle.getHintPoints(), puzzle.getBasePoints());
                } else {
                    System.out.printf("       (Hint was already used; puzzle value remains %d pts.)%n",
                            puzzle.getHintPoints());
                }
                continue;
            }

            AttemptResult result = gameService.submitAnswer(puzzle, input);
            if (result.getStatus() == AttemptStatus.CORRECT) {
                System.out.println();
                System.out.printf("[CORRECT!] Great job, %s!%n", player.getName());
                if (result.isHintUsed()) {
                    System.out.printf("Points Earned: %d pts (50%% hint reduction applied)%n",
                            result.getPointsAwarded());
                } else {
                    System.out.printf("Points Earned: %d pts (Full score - no hint used!)%n",
                            result.getPointsAwarded());
                }
                System.out.printf("Updated Total Score: %d pts%n", player.getTotalScore());
                return;
            } else if (result.getStatus() == AttemptStatus.ALREADY_SOLVED) {
                System.out.println("[INFO] This puzzle is already solved. No additional points awarded.");
                return;
            } else {
                System.out.println("[WRONG] That's not correct. Try again, type 'hint', or type 'back'.");
            }
        }
    }

    private void displayGlobalLeaderboard() {
        System.out.println(LINE);
        System.out.println("                  GLOBAL PLAYER LEADERBOARD");
        System.out.println(LINE);

        ArrayList<Player> leaderboard = gameService.getGlobalLeaderboard();
        if (leaderboard.isEmpty()) {
            System.out.println("No players registered yet.");
            return;
        }

        System.out.printf("%-6s %-20s %-18s %-8s %-8s%n",
                "Rank", "Player Name", "Country", "Solved", "Score");
        System.out.println(THIN_LINE);

        for (int i = 0; i < leaderboard.size(); i++) {
            Player p = leaderboard.get(i);
            System.out.printf("%-6d %-20s %-18s %-8d %-8d%n",
                    i + 1, p.getName(), p.getCountry(), p.getSolvedCount(), p.getTotalScore());
        }
        System.out.println(LINE);
    }

    private void displayCountryWiseScores() {
        System.out.println(LINE);
        System.out.println("             COUNTRY-WISE SCORES (Sorted A-Z)");
        System.out.println(LINE);

        TreeMap<String, Integer> countryScores = gameService.getCountryWiseScores();
        TreeMap<String, Integer> countryCounts = gameService.getCountryPlayerCounts();

        if (countryScores.isEmpty()) {
            System.out.println("No country data available yet. Register players to begin.");
            return;
        }

        System.out.printf("%-22s %-12s %-12s%n", "Country", "Players", "Total Score");
        System.out.println(THIN_LINE);

        for (Map.Entry<String, Integer> entry : countryScores.entrySet()) {
            String country = entry.getKey();
            int score = entry.getValue();
            int playerCount = countryCounts.get(country);
            System.out.printf("%-22s %-12d %-12d%n", country, playerCount, score);
        }
        System.out.println(LINE);
    }

    private void displayRegisteredPlayers() {
        System.out.println(LINE);
        System.out.println("       REGISTERED PLAYERS (In Registration Order)");
        System.out.println(LINE);

        ArrayList<Player> players = gameService.getRegisteredPlayers();
        if (players.isEmpty()) {
            System.out.println("No players registered yet.");
            return;
        }

        System.out.printf("%-4s %-20s %-18s %-8s %-8s%n",
                "#", "Player Name", "Country", "Solved", "Score");
        System.out.println(THIN_LINE);

        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            System.out.printf("%-4d %-20s %-18s %-8d %-8d%n",
                    i + 1, p.getName(), p.getCountry(), p.getSolvedCount(), p.getTotalScore());
        }
        System.out.println(LINE);
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid whole number.");
            }
        }
    }

    private String readNonEmptyLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("[!] This field cannot be empty. Please try again.");
        }
    }
}
