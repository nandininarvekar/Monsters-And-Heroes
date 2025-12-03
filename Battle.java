// Battle.java - Manages combat encounters 
import java.util.*;

public class Battle {
    private HeroParty heroParty;
    private List<Monster> monsters;
    private Scanner inputScanner;
    
    public Battle(HeroParty party, List<Monster> monsters, Scanner scanner) {
        this.heroParty = party;
        this.monsters = monsters;
        this.inputScanner = scanner;
    }
    
    public boolean startBattle() {
        System.out.println("\n" + Color.BOLD_RED + "========== BATTLE BEGINS ==========" + Color.RESET);
        displayCombatants();
        
        int roundNumber = 1;
        
        while (heroParty.hasAliveHeroes() && hasAliveMonsters()) {
            System.out.println("\n" + Color.BOLD_CYAN + "===== ROUND " + roundNumber + " =====" + Color.RESET);
            
            heroTurn();
            
            if (!hasAliveMonsters()) {
                break;
            }
            
            if (!heroParty.hasAliveHeroes()) {
                break;
            }
            
            monsterTurn();
            

            if (heroParty.hasAliveHeroes() && hasAliveMonsters()) {
                heroParty.regenerateAll();
                System.out.println("\n" + Color.GREEN + "Heroes regenerate 10% HP and Mana." + Color.RESET);
            }
            
            roundNumber++;
        }
        
        return processBattleOutcome();
    }
    
    //displays stats
    private void displayCombatants() {
        System.out.println("\n" + Color.BOLD_GREEN + "--- Heroes ---" + Color.RESET);
        for (Hero hero : heroParty.getHeroes()) {  
            hero.displayBattleInfo();
        }
        
        System.out.println("\n" + Color.BOLD_RED + "--- Monsters ---" + Color.RESET);
        for (Monster monster : getAliveMonsters()) {
            monster.displayBattleInfo();
        }
    }
    
    private void heroTurn() {
        System.out.println("\n" + Color.BOLD_CYAN + "--- HEROES' TURN ---" + Color.RESET);
        List<Hero> aliveHeroes = heroParty.getAliveHeroes();
        
        if (aliveHeroes.isEmpty()) {
            System.out.println(Color.RED + "All heroes have fainted" + Color.RESET);
            return;
        }
        
        for (Hero hero : aliveHeroes) {
            if (!hasAliveMonsters()) break;

            if (!hero.isAlive()) {
                continue;
            }
            
            System.out.println("\n" + Color.BOLD_GREEN + hero.getName() + "'s turn:" + Color.RESET);
            displayBattleOptions(hero);
            
            int action = getValidInput(1, 5);
            
            switch (action) {
                case 1:
                    performAttack(hero);
                    break;
                case 2:
                    performSpellCast(hero);
                    break;
                case 3:
                    performPotionUse(hero);
                    break;
                case 4:
                    performEquipment(hero);
                    break;
                case 5:
                    displayDetailedInfo();
                    System.out.println("\n" + hero.getName() + "'s turn:");
                    displayBattleOptions(hero);
                    action = getValidInput(1, 4);
                    
                    switch (action) {
                        case 1: 
                            performAttack(hero); 
                            break;
                        case 2: 
                            performSpellCast(hero); 
                            break;
                        case 3: 
                            performPotionUse(hero); 
                            break;
                        case 4: 
                            performEquipment(hero); 
                            break;
                    }
                    break;
            }
        }
    }
    
    private void displayBattleOptions(Hero hero) {
        System.out.println("1. Attack with weapon");
        System.out.println("2. Cast a spell");
        System.out.println("3. Use a potion");
        System.out.println("4. Change equipment");
        System.out.println("5. Display info");
    }
    
    private void performAttack(Hero hero) {
        Monster target = selectMonsterTarget();
        if (target != null) {
            hero.attack(target);
        }
    }
    
    private void performSpellCast(Hero hero) {
        List<Spell> spells = hero.getInventory().getSpells();
        
        if (spells.isEmpty()) {
            System.out.println("No spells available! Attacking instead.");
            performAttack(hero);
            return;
        }
        
        System.out.println("\nAvailable Spells:");
        for (int i = 0; i < spells.size(); i++) {
            System.out.print((i + 1) + ". ");
            spells.get(i).displayInfo();
        }
        System.out.println((spells.size() + 1) + ". Cancel (attack instead)");
        
        int choice = getValidInput(1, spells.size() + 1);
        
        if (choice == spells.size() + 1) {
            performAttack(hero);
            return;
        }
        
        Spell selectedSpell = spells.get(choice - 1);
        Monster target = selectMonsterTarget();
        
        if (target != null) {
            boolean success = hero.castSpell(selectedSpell, target);
            
            if (!success) {
                System.out.println("Spell cast failed! Attacking instead.");
                performAttack(hero);
            }
        }
    }
    
    private void performPotionUse(Hero hero) {
        List<Potion> potions = hero.getInventory().getPotions();
        
        if (potions.isEmpty()) {
            System.out.println("No potions available! Attacking instead.");
            performAttack(hero);
            return;
        }
        
        System.out.println("\nAvailable Potions:");
        for (int i = 0; i < potions.size(); i++) {
            System.out.print((i + 1) + ". ");
            potions.get(i).displayInfo();
        }
        System.out.println((potions.size() + 1) + ". Cancel (attack instead)");
        
        int choice = getValidInput(1, potions.size() + 1);
        
        if (choice == potions.size() + 1) {
            performAttack(hero);
            return;
        }
        
        Potion selectedPotion = potions.get(choice - 1);
        hero.usePotion(selectedPotion);
    }
    
    private void performEquipment(Hero hero) {
        System.out.println("\n1. Equip Weapon");
        System.out.println("2. Equip Armor");
        System.out.println("3. Cancel");
        
        int choice = getValidInput(1, 3);
        
        if (choice == 1) {
            equipWeapon(hero);
        } else if (choice == 2) {
            equipArmor(hero);
        }
    }
    
    private void equipWeapon(Hero hero) {
        List<Weapon> weapons = hero.getInventory().getWeapons();
        
        if (weapons.isEmpty()) {
            System.out.println("No weapons available!");
            return;
        }
        
        System.out.println("\nAvailable Weapons:");
        for (int i = 0; i < weapons.size(); i++) {
            System.out.print((i + 1) + ". ");
            weapons.get(i).displayInfo();
        }
        System.out.println((weapons.size() + 1) + ". Cancel");
        
        int choice = getValidInput(1, weapons.size() + 1);
        
        if (choice <= weapons.size()) {
            hero.equipWeapon(weapons.get(choice - 1));
        }
    }
    
    private void equipArmor(Hero hero) {
        List<Armor> armors = hero.getInventory().getArmors();
        
        if (armors.isEmpty()) {
            System.out.println("No armor available!");
            return;
        }
        
        System.out.println("\nAvailable Armor:");
        for (int i = 0; i < armors.size(); i++) {
            System.out.print((i + 1) + ". ");
            armors.get(i).displayInfo();
        }
        System.out.println((armors.size() + 1) + ". Cancel");
        
        int choice = getValidInput(1, armors.size() + 1);
        
        if (choice <= armors.size()) {
            hero.equipArmor(armors.get(choice - 1));
        }
    }
    
    private Monster selectMonsterTarget() {
        List<Monster> aliveMonsters = getAliveMonsters();
        
        if (aliveMonsters.isEmpty()) {
            return null;
        }
        
        if (aliveMonsters.size() == 1) {
            return aliveMonsters.get(0);
        }
        
        System.out.println("\nSelect target:");
        for (int i = 0; i < aliveMonsters.size(); i++) {
            System.out.print((i + 1) + ". ");
            aliveMonsters.get(i).displayBattleInfo();
        }
        
        int choice = getValidInput(1, aliveMonsters.size());
        return aliveMonsters.get(choice - 1);
    }
    
    private void monsterTurn() {
        System.out.println("\n" + Color.BOLD_RED + "--- MONSTERS' TURN ---" + Color.RESET);
        
        for (Monster monster : getAliveMonsters()) {
            List<Hero> aliveHeroes = heroParty.getAliveHeroes();
            
            if (aliveHeroes.isEmpty()) {
                System.out.println(Color.RED + "All heroes have fainted" + Color.RESET);
                break;
            }
            
            // Random target selection from ALIVE heroes only
            Hero target = aliveHeroes.get((int) (Math.random() * aliveHeroes.size()));
            monster.attack(target);
            
           
            if (target.hasFainted()) { }
        }
    }
    
    private boolean processBattleOutcome() {
        System.out.println("\n" + Color.BOLD_CYAN + "========== BATTLE ENDED ==========" + Color.RESET);
        
        if (heroParty.hasAliveHeroes()) {
            System.out.println(Color.BOLD_GREEN + "--- VICTORY ---" + Color.RESET);
            awardRewards();
            heroParty.reviveAllHeroes();
            return true;
        } else {
            System.out.println(Color.BOLD_RED + "--- DEFEAT ---" + Color.RESET);
            System.out.println("All heroes have fallen");
            return false;
        }
    }
    
    private void awardRewards() {
        int totalMonsterLevel = 0;
        for (Monster monster : monsters) {
            totalMonsterLevel += monster.getLevel();
        }
        
        int experienceGain = monsters.size() * 2;
        int goldGain = totalMonsterLevel * 100;
        
        System.out.println("\n" + Color.BOLD_YELLOW + "=== REWARDS ===" + Color.RESET);
        System.out.println("Experience: " + experienceGain + " per hero (only alive heroes)");
        System.out.println("Gold: " + goldGain + " per hero (only alive heroes)");
        
        // alive heroes get rewards
        for (Hero hero : heroParty.getAliveHeroes()) {
            hero.gainExperience(experienceGain);
            hero.addGold(goldGain);
            System.out.println(Color.GREEN + hero.getName() + " received rewards!" + Color.RESET);
        }
        
        // fainted heroes dont get rewards
        for (Hero hero : heroParty.getHeroes()) {
            if (hero.hasFainted()) {
                System.out.println(Color.RED + hero.getName() + " was fainted and received no rewards." + Color.RESET);
            }
        }
    }
    
    private void displayDetailedInfo() {
        System.out.println("\n===== BATTLE STATUS =====");
        displayCombatants();
    }
    
    private boolean hasAliveMonsters() {
        for (Monster monster : monsters) {
            if (monster.isAlive()) {
                return true;
            }
        }
        return false;
    }
    
    private List<Monster> getAliveMonsters() {
        List<Monster> aliveMonsters = new ArrayList<>();
        for (Monster monster : monsters) {
            if (monster.isAlive()) {
                aliveMonsters.add(monster);
            }
        }
        return aliveMonsters;
    }
    
    private int getValidInput(int min, int max) {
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