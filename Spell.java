// Spell.java - Base Spell class
public abstract class Spell extends Item {
    protected int baseDamage;
    protected int manaCost;
    protected String spellType;
    
    public Spell(String name, int cost, int level, int damage, int mana, String type) {
        super(name, cost, level);
        this.baseDamage = damage;
        this.manaCost = mana;
        this.spellType = type;
        this.remainingUses = 3; // Spells have limited uses
    }
    
    public abstract void applyEffect(Monster target);
    
    @Override
    public void displayInfo() {
        System.out.println(itemName + " (" + spellType + ") | Price: " + itemPrice + " | Level: " + requiredLevel + " | Damage: " + baseDamage + " | Mana: " + manaCost + " | Uses: " + remainingUses);
    }
    
    public int getBaseDamage() { return baseDamage; }
    public int getManaCost() { return manaCost; }
    public String getSpellType() { return spellType; }
}