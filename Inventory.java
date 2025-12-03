// Inventory.java - Manages hero's items
import java.util.*;

public class Inventory {
    private List<Weapon> weapons;
    private List<Armor> armors;
    private List<Potion> potions;
    private List<Spell> spells;
    
    public Inventory() {
        this.weapons = new ArrayList<>();
        this.armors = new ArrayList<>();
        this.potions = new ArrayList<>();
        this.spells = new ArrayList<>();
    }
    
    public void addItem(Item item) {
        if (item instanceof Weapon) {
            weapons.add((Weapon) item);
        } 
        
        else if (item instanceof Armor) {
            armors.add((Armor) item);
        } 
        
        else if (item instanceof Potion) {
            potions.add((Potion) item);
        } 
        
        else if (item instanceof Spell) {
            spells.add((Spell) item);
        }
    }
    
    public void removeItem(Item item) {
        if (item instanceof Weapon) {
            weapons.remove((Weapon) item);
        } 
        
        else if (item instanceof Armor) {
            armors.remove((Armor) item);
        } 
        
        else if (item instanceof Potion) {
            potions.remove((Potion) item);
        } 
        
        else if (item instanceof Spell) {
            spells.remove((Spell) item);
        }
    }
    
    public void displayInventory() {
        System.out.println("\n===== INVENTORY =====");
        
        System.out.println("\n--- Weapons ---");
        if (weapons.isEmpty()) {
            System.out.println("No weapons");
        } 
        
        else {
            for (int i = 0; i < weapons.size(); i++) {
                System.out.print((i + 1) + ". ");
                weapons.get(i).displayInfo();
            }
        }
        
        System.out.println("\n--- Armor ---");
        if (armors.isEmpty()) {
            System.out.println("No armor");
        } 
        
        else {
            for (int i = 0; i < armors.size(); i++) {
                System.out.print((i + 1) + ". ");
                armors.get(i).displayInfo();
            }
        }
        
        System.out.println("\n--- Potions ---");
        if (potions.isEmpty()) {
            System.out.println("No potions");
        } 
        
        else {
            for (int i = 0; i < potions.size(); i++) {
                System.out.print((i + 1) + ". ");
                potions.get(i).displayInfo();
            }
        }
        
        System.out.println("\n--- Spells ---");
        if (spells.isEmpty()) {
            System.out.println("No spells");
        } 
        
        else {
            for (int i = 0; i < spells.size(); i++) {
                System.out.print((i + 1) + ". ");
                spells.get(i).displayInfo();
            }
        }
    }
    
    // Getters
    public List<Weapon> getWeapons() { return weapons; }
    public List<Armor> getArmors() { return armors; }
    public List<Potion> getPotions() { return potions; }
    public List<Spell> getSpells() { return spells; }
}