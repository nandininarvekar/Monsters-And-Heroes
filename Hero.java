// Hero.java - Base Hero class
public abstract class Hero extends Character {
    protected int currentMana;
    protected int strength;
    protected int dexterity;
    protected int agility;
    protected int goldAmount;
    protected int experiencePoints;
    protected Inventory inventory;
    protected Weapon equippedWeapon;
    protected Armor equippedArmor;
    protected boolean hasFainted;
    protected boolean usingTwoHands;
    
    private static final int EXPERIENCE_PER_LEVEL = 10;
    private static final double SKILL_INCREASE_RATE = 0.05;
    protected static final double FAVORED_SKILL_BONUS = 0.05;
    private static final double TWO_HAND_BONUS = 1.5;
    
    public Hero(String name, int level, int mana, int strength, int dexterity, int agility, int gold, int experience) {
        super(name, level);
        this.currentMana = mana;
        this.strength = strength;
        this.dexterity = dexterity;
        this.agility = agility;
        this.goldAmount = gold;
        this.experiencePoints = experience;
        this.inventory = new Inventory();
        this.hasFainted = false;
        this.usingTwoHands = false;
        this.currentHealth = calculateMaxHealth();
    }
    
    protected int calculateMaxHealth() {
        return characterLevel * 100;
    }
    
    public void gainExperience(int amount) {
        experiencePoints += amount;
        System.out.println(characterName + " gained " + amount + " experience!");
        
        while (experiencePoints >= characterLevel * EXPERIENCE_PER_LEVEL) {
            levelUp();
        }
    }
    
    protected void levelUp() {
        characterLevel++;
        experiencePoints = 0;
        
        // Update health and mana
        currentHealth = calculateMaxHealth();
        currentMana = (int) (currentMana * 1.1);
        
        // Increase all skills by 5%
        strength = (int) (strength * (1 + SKILL_INCREASE_RATE));
        dexterity = (int) (dexterity * (1 + SKILL_INCREASE_RATE));
        agility = (int) (agility * (1 + SKILL_INCREASE_RATE));
        
        // Apply favored skill bonuses
        applyFavoredSkillBonus();
        
        System.out.println("*** " + characterName + " leveled up to level " + characterLevel + "! ***");
        System.out.println("Stats increased!");
    }
    
    protected abstract void applyFavoredSkillBonus();
    
    public int calculateAttackDamage() {
        if (equippedWeapon == null) {
            return (int) ((strength));
        }
        return (int) ((strength + equippedWeapon.getDamageValue()) );
    }
    
    public int calculateSpellDamage(Spell spell) {
        return (int) (spell.getBaseDamage() + (dexterity / 10000.0) * spell.getBaseDamage());
    }
    
    public double calculateDodgeChance() {
        return agility * 0.002;
    }
    
    public boolean attemptDodge() {
        return Math.random() < calculateDodgeChance();
    }
    
    public void equipWeapon(Weapon weapon) {
        if (weapon == null) return;
        
        if (equippedWeapon != null) {
            System.out.println("Unequipped " + equippedWeapon.getName());
        }
        
        equippedWeapon = weapon;
        System.out.println(characterName + " equipped " + weapon.getName());
    }
    
    public void equipArmor(Armor armor) {
        if (armor == null) return;
        
        if (equippedArmor != null) {
            System.out.println("Unequipped " + equippedArmor.getName());
        }
        
        equippedArmor = armor;
        System.out.println(characterName + " equipped " + armor.getName());
    }
    
    public boolean castSpell(Spell spell, Monster target) {
        if (spell.getManaCost() > currentMana) {
            System.out.println(characterName + " doesn't have enough mana!");
            return false;
        }
        
        if (spell.getRemainingUses() <= 0) {
            System.out.println(spell.getName() + " has no uses remaining!");
            return false;
        }
        
        currentMana -= spell.getManaCost();
        spell.use();
        
        int spellDamage = calculateSpellDamage(spell);
        
        if (target.attemptDodge()) {
            System.out.println(target.getName() + " dodged the spell!");
            return true;
        }
        
        target.takeDamage(spellDamage);
        spell.applyEffect(target);
        
        System.out.println(characterName + " cast " + spell.getName() + " on " + 
            target.getName() + " for " + spellDamage + " damage!");
        
        return true;
    }
    
    public void usePotion(Potion potion) {
        potion.applyEffect(this);
        inventory.removeItem(potion);
    }
    
    public void attack(Monster target) {
        if (equippedWeapon != null && equippedWeapon.getRemainingUses() <= 0) {
            System.out.println(Color.RED + equippedWeapon.getName() + " is broken!" + Color.RESET);
            equippedWeapon = null;
        }
        
        int damage = calculateAttackDamage();
        
        if (target.attemptDodge()) {
            System.out.println(Color.YELLOW + target.getName() + " dodged the attack!" + Color.RESET);
            return;
        }
        
        if (equippedWeapon != null) {
            equippedWeapon.use();
        }
        
        target.takeDamage(damage);
        System.out.println(Color.GREEN + characterName + " attacked " + Color.RED + 
            target.getName() + Color.RESET + " for " + Color.BOLD_RED + damage + 
            Color.RESET + " damage!");
    }
    

    public void takeDamage(int damage) {
        int reducedDamage = damage;
        
        if (equippedArmor != null) {
            reducedDamage = Math.max(0, damage - equippedArmor.getDamageReduction());
            equippedArmor.use();
            
            if (equippedArmor.getRemainingUses() <= 0) {
                System.out.println(Color.YELLOW + equippedArmor.getName() + " is broken!" + Color.RESET);
                equippedArmor = null;
            }
        }
        
        currentHealth -= reducedDamage;
 
        if (currentHealth <= 0) {
            currentHealth = 0;
            if (!hasFainted) {  
                faint();
            }
        }
    }
  
    public void faint() {
        hasFainted = true;
        System.out.println(Color.BOLD_RED + "--- " + characterName + " has FAINTED! ---" + Color.RESET);
    }
    

    public void revive() {
        if (!hasFainted) {
            return; 
        }
        
        hasFainted = false;
        currentHealth = calculateMaxHealth() / 2;
        currentMana = currentMana / 2;
        System.out.println(Color.BOLD_GREEN + "--- " + characterName + " has been REVIVED! ---" + Color.RESET);
        System.out.println(characterName + " HP: " + currentHealth + " | Mana: " + currentMana);
    }
    
    public void regenerate() {
        if (!hasFainted && currentHealth > 0) {
            currentHealth = (int) (currentHealth * 1.1);
            currentMana = (int) (currentMana * 1.1);
        }
    }
    
    public void addGold(int amount) {
        goldAmount += amount;
    }
    
    public boolean spendGold(int amount) {
        if (goldAmount >= amount) {
            goldAmount -= amount;
            return true;
        }
        return false;
    }
    
    public void displayDetailedInfo() {
        System.out.println("\n" + characterName + " the " + getClassName());
        System.out.println("Level: " + characterLevel + " | EXP: " + experiencePoints + "/" + (characterLevel * EXPERIENCE_PER_LEVEL));
        System.out.println("HP: " + currentHealth + " | Mana: " + currentMana);
        System.out.println("Strength: " + strength + " | Dexterity: " + dexterity + " | Agility: " + agility);
        System.out.println("Gold: " + goldAmount);
        System.out.println("Status: " + (hasFainted ? Color.RED + "FAINTED" + Color.RESET : Color.GREEN + "Active" + Color.RESET));
    }
    
    public void displayEquippedItems() {
        System.out.println("\n=== Equipped Items ===");
        System.out.println("Weapon: " + (equippedWeapon != null ? equippedWeapon.getName() + " (Uses: " + equippedWeapon.getRemainingUses() + ")" : "None"));
        System.out.println("Armor: " + (equippedArmor != null ? equippedArmor.getName() + " (Uses: " + equippedArmor.getRemainingUses() + ")" : "None"));
    }
    
    public void displayBattleInfo() {
        String statusColor = hasFainted ? Color.RED : Color.GREEN;
        String statusText = hasFainted ? " [FAINTED]" : "";
        System.out.println(statusColor + characterName + statusText + Color.RESET + 
            " [HP:" + Color.BOLD_GREEN + currentHealth + Color.RESET + 
            " MP:" + Color.BOLD_CYAN + currentMana + Color.RESET + "]");
    }
    
    protected abstract String getClassName();
    
    // Getters and Setters
    public int getCurrentMana() { return currentMana; }
    public int getStrength() { return strength; }
    public int getDexterity() { return dexterity; }
    public int getAgility() { return agility; }
    public int getGoldAmount() { return goldAmount; }
    public int getExperiencePoints() { return experiencePoints; }
    public Inventory getInventory() { return inventory; }
    public Weapon getEquippedWeapon() { return equippedWeapon; }
    public Armor getEquippedArmor() { return equippedArmor; }
    public boolean hasFainted() { return hasFainted; }
    
    public boolean isAlive() { 
        return !hasFainted && currentHealth > 0; 
    }
    
    public void setCurrentMana(int mana) { this.currentMana = mana; }
    public void setStrength(int str) { this.strength = str; }
    public void setDexterity(int dex) { this.dexterity = dex; }
    public void setAgility(int agi) { this.agility = agi; }
}