package view;

import controller.PlayerController;
import model.Player;
import java.util.Scanner;

public class PlayerView {
    private PlayerController controller;
    private Scanner scanner;

    public PlayerView(PlayerController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n--- IPL Player Management ---");
            System.out.println("1. Add Player");
            System.out.println("2. View All Players");
            System.out.println("3. View Top Scorer");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();  // consume newline

            switch (choice) {
                case 1 -> addPlayer();
                case 2 -> displayPlayers();
                case 3 -> displayTopScorer();
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    private void addPlayer() {
        System.out.print("Enter player name: ");
        String name = scanner.nextLine();
        System.out.print("Enter total runs: ");
        int runs = scanner.nextInt();
        System.out.print("Enter number of matches: ");
        int matches = scanner.nextInt();
        controller.addPlayer(name, runs, matches);
        System.out.println("Player added successfully!");
    }

    private void displayPlayers() {
        for (Player player : controller.getAllPlayers()) {
            System.out.println("Name: " + player.getName() + ", Runs: " + player.getRuns()
                    + ", Matches: " + player.getMatches()
                    + ", Average: " + String.format("%.2f", player.getAverage()));
        }
    }

    private void displayTopScorer() {
        Player top = controller.getTopScorer();
        if (top != null) {
            System.out.println("Top Scorer: " + top.getName() + " with " + top.getRuns() + " runs");
        } else {
            System.out.println("No players available.");
        }
    }
}
