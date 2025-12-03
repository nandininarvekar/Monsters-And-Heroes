// Armor.java - Armor extended from item class
public class Armor extends Item {
    private int damageReduction;
    
    public Armor(String name, int cost, int level, int reduction) {
        super(name, cost, level);
        this.damageReduction = reduction;
    }
    
    @Override
    public void displayInfo() {
        System.out.println(itemName + " | Price: " + itemPrice + " | Level: " + requiredLevel + " | Defense: " + damageReduction + " | Uses: " + remainingUses);
    }
    
    public int getDamageReduction() { return damageReduction; }
}