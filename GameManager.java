// GameManager.java - Main controller for all games, made for scalability and flexibility while extending to new games
import java.util.*;

public class GameManager {
    private Scanner scanner;
    private Game currentGame;
    private boolean running;

    public GameManager() {
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    public void start() {
        displayWelcomeMessage();

        while (running) {
            showMainMenu();
        }

        displayExitMessage();
    }

    private void displayWelcomeMessage() {
        System.out.println("===========================================");
        System.out.println("   LEGENDS: MONSTERS AND HEROES");
        System.out.println("===========================================");
        System.out.println();
        System.out.println("Welcome to the Legends game!");
        System.out.println("Lead a party of heroes against monsters");
    }

    private void showMainMenu() {
        System.out.println("\n----- Main Menu -----");
        System.out.println("1. Play Legends: Monsters and Heroes");
        System.out.println("2. View Game Instructions");
        System.out.println("3. Exit");
        System.out.print("\nEnter your choice (1-3): ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                playGame(new MonstersAndHeroesGame());
                break;
            case "2":
                displayInstructions();
                break;
            case "3":
                running = false;
                break;
            default:
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
        }
    }

    private void playGame(Game game) {
        currentGame = game;
        boolean playingThisGame = true;

        while (playingThisGame) {
            game.initialize();
            game.play();
            playingThisGame = showPostGameMenu(game);
        }
    }

    private boolean showPostGameMenu(Game game) {
        System.out.println("\n=== What would you like to do? ===");
        System.out.println("1. Play " + game.getGameName() + " again");
        System.out.println("2. Return to main menu");
        System.out.println("3. Exit");
        System.out.print("\nEnter your choice (1-3): ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                game.reset();
                return true;
            case "2":
                return false;
            case "3":
                running = false;
                return false;
            default:
                System.out.println("Invalid choice. Returning to main menu.");
                return false;
        }
    }

    private void displayInstructions() {
        System.out.println("\n=== HOW TO PLAY ===");
        System.out.println("\nGAME OBJECTIVE:");
        System.out.println("Lead your party of heroes across a grid-based world,");
        System.out.println("battle monsters, gain experience, and level up!");
        
        System.out.println("\nCONTROLS:");
        System.out.println("  W/w - Move Up");
        System.out.println("  A/a - Move Left");
        System.out.println("  S/s - Move Down");
        System.out.println("  D/d - Move Right");
        System.out.println("  M/m - Enter Market");
        System.out.println("  I/i - Show Hero Information");
        System.out.println("  P/p - Open Inventory");
        System.out.println("  Q/q - Quit Game");
        
        System.out.println("\nGAMEPLAY:");
        System.out.println("- Navigate the world grid using WASD keys");
        System.out.println("- Visit markets (M tiles) to buy/sell items");
        System.out.println("- Equip yourself with Spells, Armour, Potions and Weapons");
        System.out.println("- Battle monsters on randomly spawned on common tiles");
        System.out.println("- Defeat monsters to gain gold and experience");
        System.out.println("- Level up to increase your heroes' abilities");
        
        System.out.println("\nHERO CLASSES:");
        System.out.println("- Warrior: Favored in Strength and Agility");
        System.out.println("- Sorcerer: Favored in Dexterity and Agility");
        System.out.println("- Paladin: Favored in Strength and Dexterity");
  
        
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    private void displayExitMessage() {
        System.out.println("\nThank you for playing Legends: Monsters and Heroes!");
        System.out.println("Goodbye!\n");
    }
}