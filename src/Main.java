import java.util.Scanner;
import java.util.Random;
import java.io.File;

public class Main{
    private static final String RECORDS_FILE = "data/results.txt";
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rd = new Random(System.currentTimeMillis());
        Expedition expedition = new Expedition();
        boolean isRunning = true;
        printWelcome();
        while (isRunning){
            printMenu();
            System.out.print("Enter your choice: ");
            if (!sc.hasNextLine()){
                break;
            }
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    int row = rd.nextInt(8) + 5;
                    int col = rd.nextInt(8) + 5;
                    if (expedition.startNewGame(row, col)) {
                        play(sc, expedition);
                    }
                    break;
                case "2":
                    String[][] records = ResultStore.loadRecords(RECORDS_FILE);
                    if (records.length == 0) {
                        System.out.println("No records found.");
                    } else {
                        System.out.println("\n   GAME RECORDS    ");
                        for (String[] rec : records) {
                            System.out.println("Player: " + rec[0] + " | Score: " + rec[1] + " | Outcome: " + rec[2]);
                        }
                        int best = ResultStore.highestWinningScore(records);
                        System.out.println("Highest Winning Score: " + (best == -1 ? "None" : best));
                    }
                    break;
                case "3":
                    System.out.println("Exiting Relic Expedition. Goodbye!");
                    isRunning = false;
                    break;
                default:
                    String menuResult = expedition.execute(choice);
                    if (!(menuResult.equals("INVALID_COMMAND") || menuResult.equals("NOT_ACTIVE"))) {
                        if (!menuResult.isEmpty()) System.out.println(menuResult);
                    } else {
                        System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                    }
            }
        }
        sc.close();
    }
    public static void play(Scanner sc, Expedition expedition) {
        while (expedition.getStatus().equals("ACTIVE")) {
            System.out.println("\n" + expedition.renderMap());
            System.out.println("Energy: " + expedition.getEnergy() + " out of " + expedition.getMaxEnergy() + " | Relics: " + expedition.getCollectedRelics() + " needed: " + expedition.getRequiredRelics() + " | Moves: " + expedition.getMoves());
            System.out.print("Enter command (U, D, L, R, status, map, help, quit): ");
            if (!sc.hasNextLine()) {
                return;
            }
            String command = sc.nextLine();
            String result = expedition.execute(command);
            if (command.trim().equalsIgnoreCase("map")) {
                System.out.println("\n" + result);
            } else {
                System.out.println("Result: " + result);
            }
        }
        System.out.println("\n" + expedition.renderMap());
        System.out.println("Game Over! Status: " + expedition.getStatus() + " | Score: " + expedition.getScore());
        new File("data").mkdirs();
        while (true) {
            System.out.print("Enter your name to save the record (1-20 chars, letters/digits/-/_): ");
            if (!sc.hasNextLine()) break;
            String playerName = sc.nextLine().trim();
            if (ResultStore.appendResult(RECORDS_FILE, playerName, expedition.getScore(), expedition.getStatus())) {
                System.out.println("Record saved successfully.");
                String[][] records = ResultStore.loadRecords(RECORDS_FILE);
                int best = ResultStore.highestWinningScore(records);
                if (best == -1) {
                    System.out.println("No winning record is available.");
                } else {
                    System.out.println("Highest Winning Score: " + best);
                }
                break;
            } else {
                System.out.println("Please enter a valid name (1-20 chars: letters, digits, '-' or '_').");
            }
        }
    }
    private static void printWelcome() {
        System.out.println("==========================================");
        System.out.println("             RELIC EXPEDITION             ");
        System.out.println("==========================================");
        System.out.println("Objective: Collect all relics (R) and reach the exit (X)");
        System.out.println("before your energy runs out!");
        System.out.println("\nMap Symbols:");
        System.out.println("  @ : Player (You)        . : Empty space");
        System.out.println("  S : Start               X : Exit");
        System.out.println("  R : Relic (+100 pts)    H : Hazard (-2 extra energy)");
        System.out.println("  C : Supply Cache (+5 energy, once)");
        System.out.println("==========================================");
        // We will only access this method from the main class. It is better to use private instead of public.
    }
    private static void printMenu() {
        System.out.println("1. New Game");
        System.out.println("2. View Records");
        System.out.println("3. Exit");
        System.out.println("(or write a command.)");
    }
}