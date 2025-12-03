// Character.java - Base class for all Heroes and Monsters
public abstract class Character {
    protected String characterName;
    protected int characterLevel;
    protected int currentHealth;
    
    // Constructor that Hero and Monster classes will call
    public Character(String name, int level) {
        this.characterName = name;
        this.characterLevel = level;
    }
    
    // Getters

    public boolean isAlive() { 
        return currentHealth > 0; 
    }
    public String getName() { 
        return characterName; 
    }

    public int getLevel() { 
        return characterLevel; 
    }
    public int getCurrentHealth() { 
        return currentHealth; 
    }
    

    public String toString() {
        return characterName; 
    }
    
    // Setter
    public void setCurrentHealth(int health) { 
        this.currentHealth = health; 
    }
}