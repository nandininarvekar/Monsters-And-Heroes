// MarketInterface.java - Handles market interactions
import java.util.*;

public class MarketInteraction {
    private Market market;
    private HeroParty heroParty;
    private Scanner inputScanner;
    
    public MarketInteraction(Market market, HeroParty heroParty, Scanner scanner) {
        this.market = market;
        this.heroParty = heroParty;
        this.inputScanner = scanner;
    }
    
    public void openMarket() {
        System.out.println("\n========== WELCOME TO THE MARKET ==========");
        System.out.println("Heroes may buy and sell items individually.");
        
        boolean inMarket = true;
        
        while (inMarket) {
            System.out.println("\n1. Buy Items");
            System.out.println("2. Sell Items");
            System.out.println("3. Repair Items");
            System.out.println("4. Exit Market");
            
            int choice = getValidInput(1, 4);
            
            switch (choice) {
                case 1:
                    buyItems();
                    break;
                case 2:
                    sellItems();
                    break;
                case 3:
                    repairItems();
                    break;
                case 4:
                    inMarket = false;
                    System.out.println("Thank you for visiting!");
                    break;
            }
        }
    }
    
    private void buyItems() {
        Hero selectedHero = selectHero();
        if (selectedHero == null) return;
        
        market.displayItems();
        
        if (market.getItemCount() == 0) {
            System.out.println("No items available.");
            return;
        }
        
        System.out.println((market.getItemCount() + 1) + ". Cancel");
        System.out.println("\n" + selectedHero.getName() + " has " + 
            selectedHero.getGoldAmount() + " gold.");
        
        int choice = getValidInput(1, market.getItemCount() + 1);
        
        if (choice == market.getItemCount() + 1) return;
        
        Item selectedItem = market.getItem(choice - 1);
        
        if (selectedItem.getRequiredLevel() > selectedHero.getLevel()) {
            System.out.println("Hero level too low! Required level: " + selectedItem.getRequiredLevel());
            return;
        }
        
        if (selectedHero.getGoldAmount() < selectedItem.getPrice()) {
            System.out.println("Not enough gold! Need " + selectedItem.getPrice() + " gold.");
            return;
        }
        
        selectedHero.spendGold(selectedItem.getPrice());
        selectedHero.getInventory().addItem(selectedItem);
        market.removeItem(selectedItem);
        
        System.out.println(selectedHero.getName() + " purchased " + selectedItem.getName() + "!");
    }
    
    private void sellItems() {
        Hero selectedHero = selectHero();
        if (selectedHero == null) return;
        
        selectedHero.getInventory().displayInventory();
        
        System.out.println("\nSelect item type to sell:");
        System.out.println("1. Weapon");
        System.out.println("2. Armor");
        System.out.println("3. Potion");
        System.out.println("4. Spell");
        System.out.println("5. Cancel");
        
        int typeChoice = getValidInput(1, 5);
        if (typeChoice == 5) return;
        
        List<? extends Item> items = null;
        
        switch (typeChoice) {
            case 1:
                items = selectedHero.getInventory().getWeapons();
                break;
            case 2:
                items = selectedHero.getInventory().getArmors();
                break;
            case 3:
                items = selectedHero.getInventory().getPotions();
                break;
            case 4:
                items = selectedHero.getInventory().getSpells();
                break;
        }
        
        if (items == null || items.isEmpty()) {
            System.out.println("No items of this type to sell!");
            return;
        }
        
        System.out.println("\nSelect item to sell:");
        for (int i = 0; i < items.size(); i++) {
            System.out.print((i + 1) + ". ");
            items.get(i).displayInfo();
            System.out.println("   Sell price: " + items.get(i).getSellPrice());
        }
        
        int itemChoice = getValidInput(1, items.size());
        Item itemToSell = items.get(itemChoice - 1);
        
        int sellPrice = itemToSell.getSellPrice();
        selectedHero.addGold(sellPrice);
        selectedHero.getInventory().removeItem(itemToSell);
        market.addItem(itemToSell);
        
        System.out.println(selectedHero.getName() + " sold " + itemToSell.getName() + 
            " for " + sellPrice + " gold!");
    }
    
    private void repairItems() {
        Hero selectedHero = selectHero();
        if (selectedHero == null) return;
        
        System.out.println("\nSelect item type to repair:");
        System.out.println("1. Weapon");
        System.out.println("2. Armor");
        System.out.println("3. Spell");
        System.out.println("4. Cancel");
        
        int typeChoice = getValidInput(1, 4);
        if (typeChoice == 4) return;
        
        List<? extends Item> items = null;
        
        switch (typeChoice) {
            case 1:
                items = selectedHero.getInventory().getWeapons();
                break;
            case 2:
                items = selectedHero.getInventory().getArmors();
                break;
            case 3:
                items = selectedHero.getInventory().getSpells();
                break;
        }
        
        if (items == null || items.isEmpty()) {
            System.out.println("No items of this type!");
            return;
        }
        
        System.out.println("\nSelect item to repair:");
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            System.out.print((i + 1) + ". ");
            item.displayInfo();
            System.out.println("   Repair cost: " + (item.getPrice() / 2));
        }
        
        int itemChoice = getValidInput(1, items.size());
        Item itemToRepair = items.get(itemChoice - 1);
        
        int repairCost = itemToRepair.getPrice() / 2;
        
        if (selectedHero.getGoldAmount() < repairCost) {
            System.out.println("Not enough gold! Need " + repairCost + " gold.");
            return;
        }
        
        selectedHero.spendGold(repairCost);
        itemToRepair.repair();
        
        System.out.println(itemToRepair.getName() + " has been repaired!");
    }
    
    private Hero selectHero() {
        List<Hero> heroes = heroParty.getHeroes();
        
        System.out.println("\nSelect a hero:");
        for (int i = 0; i < heroes.size(); i++) {
            System.out.println((i + 1) + ". " + heroes.get(i).getName() + 
                " [Gold: " + heroes.get(i).getGoldAmount() + "]");
        }
        System.out.println((heroes.size() + 1) + ". Cancel");
        
        int choice = getValidInput(1, heroes.size() + 1);
        
        if (choice == heroes.size() + 1) {
            return null;
        }
        
        return heroes.get(choice - 1);
    }
    
    private int getValidInput(int min, int max) {
        while (true) {
            try {
                System.out.print("Enter choice (" + min + "-" + max + "): ");
                int input = Integer.parseInt(inputScanner.nextLine().trim());
                
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.println("Please enter a number between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}