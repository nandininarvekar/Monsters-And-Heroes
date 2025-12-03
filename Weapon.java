// Weapon.java - Weapon item class
public class Weapon extends Item {
    private int damageValue;
    private int requiredHands;
    
    public Weapon(String name, int cost, int level, int damage, int hands) {
        super(name, cost, level);
        this.damageValue = damage;
        this.requiredHands = hands;
    }
    
    @Override
    public void displayInfo() {
        System.out.println(itemName + " | Price: " + itemPrice + " | Level: " + requiredLevel + " | Damage: " + damageValue + " | Hands: " + requiredHands + " | Uses: " + remainingUses);
    }
    
    public int getDamageValue() { return damageValue; }
    public int getRequiredHands() { return requiredHands; }
}