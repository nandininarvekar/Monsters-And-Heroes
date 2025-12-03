// Item.java - Base class for all items
public abstract class Item {
    protected String itemName;
    protected int itemPrice;
    protected int requiredLevel;
    protected int remainingUses;
    protected static final int DEFAULT_USES = 5;
    
    public Item(String name, int cost, int level) {
        this.itemName = name;
        this.itemPrice = cost;
        this.requiredLevel = level;
        this.remainingUses = DEFAULT_USES;
    }
    
    public void use() {
        if (remainingUses > 0) {
            remainingUses--;
        }
    }
    
    public int getSellPrice() {
        return itemPrice / 2;
    }
    
    public boolean canBeUsed() {
        return remainingUses > 0;
    }
    
    public void repair() {
        remainingUses = DEFAULT_USES;
    }
    
    public abstract void displayInfo();
    
    // Getters
    public String getName() { return itemName; }
    public int getPrice() { return itemPrice; }
    public int getRequiredLevel() { return requiredLevel; }
    public int getRemainingUses() { return remainingUses; }
}