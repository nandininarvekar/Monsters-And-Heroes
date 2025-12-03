// Market.java - Manages items for sale
import java.util.*;

public class Market {
    private List<Item> itemsForSale;
    
    public Market() {
        this.itemsForSale = new ArrayList<>();
        initializeMarketInventory();
    }
    
    private void initializeMarketInventory() {
        DataLoader dataLoader = new DataLoader();
        
        // Load random selection of items
        List<Weapon> allWeapons = dataLoader.loadWeapons();
        List<Armor> allArmor = dataLoader.loadArmor();
        List<Potion> allPotions = dataLoader.loadPotions();
        List<Spell> allSpells = dataLoader.loadAllSpells();
        
        // Add random items to market
        addRandomItems(allWeapons, 3);
        addRandomItems(allArmor, 2);
        addRandomItems(allPotions, 4);
        addRandomItems(allSpells, 3);
    }
    
    private void addRandomItems(List<? extends Item> items, int count) {
        List<Item> shuffled = new ArrayList<>(items);
        Collections.shuffle(shuffled);
        
        for (int i = 0; i < Math.min(count, shuffled.size()); i++) {
            itemsForSale.add(shuffled.get(i));
        }
    }
    
    public void displayItems() {
        System.out.println("\n===== MARKET INVENTORY =====");
        
        if (itemsForSale.isEmpty()) {
            System.out.println("No items available for sale.");
            return;
        }
        
        for (int i = 0; i < itemsForSale.size(); i++) {
            System.out.print((i + 1) + ". ");
            itemsForSale.get(i).displayInfo();
        }
    }
    
    public Item getItem(int index) {
        if (index >= 0 && index < itemsForSale.size()) {
            return itemsForSale.get(index);
        }
        return null;
    }
    
    public void removeItem(Item item) {
        itemsForSale.remove(item);
    }
    
    public void addItem(Item item) {
        itemsForSale.add(item);
    }
    
    public int getItemCount() {
        return itemsForSale.size();
    }
}