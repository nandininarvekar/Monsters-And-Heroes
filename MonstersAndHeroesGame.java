// MonstersAndHeroesGame.java - Extends Game abstract class 
import java.util.*;

public class MonstersAndHeroesGame extends Game {
    private WorldMap worldMap;
    private HeroParty heroParty;
    private Scanner inputScanner, worldSize;
    private boolean isGameActive;
    private static final double BATTLE_ENCOUNTER_PROBABILITY = 0.40;
    
    public MonstersAndHeroesGame() {
        this.inputScanner = new Scanner(System.in);
        this.isGameActive = true;
        this.state = new GameState();
    }
    
    @Override
    public void initialize() {
        displayWelcomeMessage();
        initializeHeroParty();
        System.out.print("\nEnter size of world (enter a single integer to define edge length of square world): ");
        worldSize = new Scanner(System.in);
        String choice = worldSize.nextLine().trim();
        int intWorldChoice = Integer.parseInt(choice);

        initializeWorld(intWorldChoice);
    }
    
    @Override
    public void play() {
        state.setGameInProgress(true);
        display();
        gameLoop();
    }
    
    @Override
    public boolean isGameOver() {
        return !isGameActive || !heroParty.hasAliveHeroes();
    }
    
    @Override
    public void reset() {
        this.isGameActive = true;
        state.reset();
    }
    
    @Override
    public void display() {
        if (worldMap != null) {
            worldMap.displayMap(heroParty.getCurrentRow(), heroParty.getCurrentColumn());
        }
    }
    
    @Override
    public String getGameName() {
        return "Legends: Monsters and Heroes";
    }
    
    @Override
    protected void processTurn() {
        System.out.println("\nEnter your next move: w/a/s/d/i/p/q/m (if on market tile):");
        String playerInput = inputScanner.nextLine().trim().toUpperCase();
        
        if (playerInput.isEmpty()) return;
        
        processPlayerAction(playerInput.charAt(0));
    }
    
    @Override
    protected void announceResult() {
        if (!heroParty.hasAliveHeroes()) {
            System.out.println("\n*** GAME OVER ***");
            System.out.println("All heroes have fallen. Your adventure ends here.");
        } else {
            System.out.println("\nThank you for playing Legends: Monsters and Heroes!");
        }
    }
    
    private void displayWelcomeMessage() {
        System.out.println("Welcome, Player!");
        System.out.println();
        displayControls();
    }
    
    private void displayControls() {
        System.out.println("CONTROLS:");
        System.out.println("  W/w - Move Up");
        System.out.println("  A/a - Move Left");
        System.out.println("  S/s - Move Down");
        System.out.println("  D/d - Move Right");
        System.out.println("  M/m - Enter Market (when on market tile)");
        System.out.println("  I/i - Show Hero Information");
        System.out.println("  P/p - Open Inventory");
        System.out.println("  Q/q - Quit Game");
        System.out.println();
    }
    
    private void initializeHeroParty() {
        System.out.println("How many heroes will join your party? (1-3): ");
        int partySize = getValidIntegerInput(1, 3);
        
        List<Hero> heroes = new ArrayList<>();
        DataLoader dataLoader = new DataLoader();
        
        for (int i = 0; i < partySize; i++) {
            System.out.println("\nChoosing Hero " + (i + 1) + ":");
            Hero selectedHero = selectHero(dataLoader);
            heroes.add(selectedHero);
            System.out.println(selectedHero.getName() + " has joined your party!");
        }
        
        this.heroParty = new HeroParty(heroes);
    }
    
    private Hero selectHero(DataLoader dataLoader) {
        System.out.println("\nSelect hero class:");
        System.out.println("1. Warrior (favored in Strength and Agility)");
        System.out.println("2. Sorcerer (favored in Dexterity and Agility)");
        System.out.println("3. Paladin (favored in Strength and Dexterity)");
        
        int classChoice = getValidIntegerInput(1, 3);
        List<Hero> availableHeroes = new ArrayList<>();
        
        switch (classChoice) {
            case 1:
                availableHeroes.addAll(dataLoader.loadWarriors());
                break;
            case 2:
                availableHeroes.addAll(dataLoader.loadSorcerers());
                break;
            case 3:
                availableHeroes.addAll(dataLoader.loadPaladins());
                break;
        }
        
        System.out.println("\nAvailable Heroes:");
        for (int i = 0; i < availableHeroes.size(); i++) {
            Hero hero = availableHeroes.get(i);
            System.out.println((i + 1) + ". " + hero.getName() + " [STR:" + hero.getStrength() + " DEX:" + hero.getDexterity() + " AGI:" + hero.getAgility() + " MANA:" + hero.getCurrentMana() + "]");
        }
        
        int heroChoice = getValidIntegerInput(1, availableHeroes.size());
        return availableHeroes.get(heroChoice - 1);
    }
    
    private void initializeWorld(int choice) {
        this.worldMap = new WorldMap(choice, choice);
        System.out.println("World created! Your adventure begins now.");
        // worldMap.displayMap(heroParty.getCurrentRow(), heroParty.getCurrentColumn());
    }
    
    private void gameLoop() {
        while (isGameActive && heroParty.hasAliveHeroes()) {
            System.out.println("\nEnter your next move: w/a/s/d/i/p/q/m (if on market tile):");
            String playerInput = inputScanner.nextLine().trim().toUpperCase();
            
            if (playerInput.isEmpty()) continue;
            
            processPlayerAction(playerInput.charAt(0));
        }
        
        if (!heroParty.hasAliveHeroes()) {
            System.out.println("\n*** GAME OVER ***");
            System.out.println("All heroes have fallen. Your adventure ends here.");
        } else {
            System.out.println("\nThank you for playing Legends: Monsters and Heroes!");
        }
    }
    
    private void processPlayerAction(char action) {
        switch (action) {
            case 'W':
                moveParty(-1, 0);
                break;
            case 'A':
                moveParty(0, -1);
                break;
            case 'S':
                moveParty(1, 0);
                break;
            case 'D':
                moveParty(0, 1);
                break;
            case 'M':
                enterMarket();
                break;
            case 'I':
                displayHeroInformation();
                break;
            case 'P':
                manageInventory();
                break;
            case 'Q':
                quitGame();
                break;
            default:
                System.out.println("Invalid command. Please try again.");
                displayControls();
        }
    }
    
    private void moveParty(int rowDelta, int colDelta) {
        int newRow = heroParty.getCurrentRow() + rowDelta;
        int newCol = heroParty.getCurrentColumn() + colDelta;
        
        if (!worldMap.isValidPosition(newRow, newCol)) {
            System.out.println(Color.RED + "You cannot move there - out of bounds!" + Color.RESET);
            return;
        }
        
        Tile destinationTile = worldMap.getTile(newRow, newCol);
        
        if (!destinationTile.isAccessible()) {
            System.out.println(Color.RED + "You cannot move there - the path is blocked!" + Color.RESET);
            return;
        }
        
        heroParty.setPosition(newRow, newCol);
        System.out.println(Color.GREEN + "Party moved successfully.\n" + Color.RESET);
        worldMap.displayMap(newRow, newCol);
        
        if (destinationTile instanceof CommonTile) {
            checkForBattle();
        } else if (destinationTile instanceof MarketTile) {
            System.out.println(Color.YELLOW + "You've arrived at a market! Press M to enter." + Color.RESET);
        }
    }
    
    private void checkForBattle() {
        if (Math.random() < BATTLE_ENCOUNTER_PROBABILITY) {
            System.out.println("\n" + Color.BOLD_RED + "=== MONSTERS APPEAR ===" + Color.RESET);
            initiateBattle();
            display();
        }
    }
    
    private void initiateBattle() {
        DataLoader dataLoader = new DataLoader();
        int highestHeroLevel = heroParty.getHighestLevel();
        int numberOfMonsters = heroParty.getAliveHeroCount();
        
        List<Monster> monsters = new ArrayList<>();
        for (int i = 0; i < numberOfMonsters; i++) {
            Monster monster = dataLoader.loadRandomMonster(highestHeroLevel);
            monsters.add(monster);
        }
        
        Battle Battle = new Battle(heroParty, monsters, inputScanner);
        boolean heroesWon = Battle.startBattle();
        
        if (!heroesWon) {
            isGameActive = false;
        }
    }
    
    private void enterMarket() {
        Tile currentTile = worldMap.getTile(heroParty.getCurrentRow(), heroParty.getCurrentColumn());
        
        if (!(currentTile instanceof MarketTile)) {
            System.out.println("You are not at a market!");
            return;
        }
        
        MarketTile marketTile = (MarketTile) currentTile;
        MarketInteraction market = new MarketInteraction(marketTile.getMarket(), heroParty, inputScanner);
        market.openMarket();
        display();
    }
    
    private void displayHeroInformation() {
        System.out.println("\n========== HERO PARTY INFORMATION ==========");
        for (Hero hero : heroParty.getHeroes()) {
            hero.displayDetailedInfo();
            System.out.println("-------------------------------------------");
        }
    }
    
    private void manageInventory() {
        System.out.println("\n===== INVENTORY MANAGEMENT =====");
        System.out.println("Select a hero to manage:");
        
        List<Hero> heroes = heroParty.getAliveHeroes();
        for (int i = 0; i < heroes.size(); i++) {
            System.out.println((i + 1) + ". " + heroes.get(i).getName());
        }
        
        int choice = getValidIntegerInput(1, heroes.size());
        Hero selectedHero = heroes.get(choice - 1);
        
        manageHeroInventory(selectedHero);
    }
    
    private void manageHeroInventory(Hero hero) {
        boolean managingInventory = true;
        
        while (managingInventory) {
            System.out.println("\n=== " + hero.getName() + "'s Inventory ===");
            System.out.println("1. Equip Weapon");
            System.out.println("2. Equip Armor");
            System.out.println("3. Use Potion");
            System.out.println("4. View Equipped Items");
            System.out.println("5. Back");
            
            int choice = getValidIntegerInput(1, 5);
            
            switch (choice) {
                case 1:
                    equipWeapon(hero);
                    break;
                case 2:
                    equipArmor(hero);
                    break;
                case 3:
                    usePotion(hero);
                    break;
                case 4:
                    hero.displayEquippedItems();
                    break;
                case 5:
                    managingInventory = false;
                    break;
            }
        }
    }
    
    private void equipWeapon(Hero hero) {
        List<Weapon> weapons = hero.getInventory().getWeapons();
        
        if (weapons.isEmpty()) {
            System.out.println("No weapons in inventory!");
            return;
        }
        
        System.out.println("\nAvailable Weapons:");
        for (int i = 0; i < weapons.size(); i++) {
            Weapon weapon = weapons.get(i);
            System.out.println((i + 1) + ". " + weapon.getName() + " [DMG:" + weapon.getDamageValue() + " HANDS:" + weapon.getRequiredHands() + " USES:" + weapon.getRemainingUses() + "]");
        }
        System.out.println((weapons.size() + 1) + ". Cancel");
        
        int choice = getValidIntegerInput(1, weapons.size() + 1);
        if (choice <= weapons.size()) {
            hero.equipWeapon(weapons.get(choice - 1));
            System.out.println("Weapon equipped!");
        }
    }
    
    private void equipArmor(Hero hero) {
        List<Armor> armors = hero.getInventory().getArmors();
        
        if (armors.isEmpty()) {
            System.out.println("No armor in inventory!");
            return;
        }
        
        System.out.println("\nAvailable Armor:");
        for (int i = 0; i < armors.size(); i++) {
            Armor armor = armors.get(i);
            System.out.println((i + 1) + ". " + armor.getName() + 
                " [DEF:" + armor.getDamageReduction() + " USES:" + armor.getRemainingUses() + "]");
        }
        System.out.println((armors.size() + 1) + ". Cancel");
        
        int choice = getValidIntegerInput(1, armors.size() + 1);
        if (choice <= armors.size()) {
            hero.equipArmor(armors.get(choice - 1));
            System.out.println("Armor equipped!");
        }
    }
    
    private void usePotion(Hero hero) {
        List<Potion> potions = hero.getInventory().getPotions();
        
        if (potions.isEmpty()) {
            System.out.println("No potions in inventory!");
            return;
        }
        
        System.out.println("\nAvailable Potions:");
        for (int i = 0; i < potions.size(); i++) {
            Potion potion = potions.get(i);
            System.out.println((i + 1) + ". " + potion.getName() + 
                " [Effect:" + potion.getAttributeAffected() + " +" + potion.getEffectAmount() + "]");
        }
        System.out.println((potions.size() + 1) + ". Cancel");
        
        int choice = getValidIntegerInput(1, potions.size() + 1);
        if (choice <= potions.size()) {
            Potion potion = potions.get(choice - 1);
            hero.usePotion(potion);
            System.out.println(hero.getName() + " used " + potion.getName() + "!");
        }
    }
    
    private void quitGame() {
        System.out.println("\nAre you sure you want to quit? (Y/N)");
        String confirmation = inputScanner.nextLine().trim().toUpperCase();
        
        if (confirmation.equals("Y")) {
            isGameActive = false;
            System.out.println("Thanks for playing!");
        }
    }
    
    private int getValidIntegerInput(int min, int max) {
        while (true) {
            try {
                System.out.print("Enter choice (" + min + "-" + max + "): ");
                int input = Integer.parseInt(inputScanner.nextLine().trim());
                
                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}