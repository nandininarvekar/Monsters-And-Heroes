// Monster.java - Base Monster class
public abstract class Monster extends Character {
    protected int baseDamage;
    protected int defenseValue;
    protected double dodgeChance;
    protected boolean isDefeated;
    
    public Monster(String name, int level, int damage, int defense, double dodgeChance) {
        super(name, level);
        this.baseDamage = damage;
        this.defenseValue = defense;
        this.dodgeChance = dodgeChance;
        this.currentHealth = calculateMaxHealth();
        this.isDefeated = false;
    }
    
    protected int calculateMaxHealth() {
        return characterLevel * 100;
    }
    
    public int calculateAttackDamage() {
        return baseDamage;
    }
    
    public boolean attemptDodge() {
        return Math.random() < (dodgeChance * 0.01);
    }
    
    public void attack(Hero target) {
        if (target.attemptDodge()) {
            System.out.println(Color.YELLOW + target.getName() + " dodged " + characterName + "'s attack!" + Color.RESET);
            return;
        }
        
        int damage = calculateAttackDamage();
        target.takeDamage(damage);
        
        System.out.println(Color.RED + characterName + Color.RESET + " attacked " + Color.GREEN + target.getName() + Color.RESET + " for " + Color.BOLD_RED + damage + Color.RESET + " damage!");
    }
    
    public void takeDamage(int incomingDamage) {
        int reducedDamage = Math.max(0, incomingDamage - defenseValue);
        currentHealth -= reducedDamage;
        
        if (currentHealth <= 0) {
            currentHealth = 0;
            defeat();
        }
    }
    
    private void defeat() {
        isDefeated = true;
        System.out.println(characterName + " has been defeated!");
    }
    
    public void reduceBaseDamage(int reductionAmount) {
        baseDamage = Math.max(0, baseDamage - reductionAmount);
    }
    
    public void reduceDefense(int reductionAmount) {
        defenseValue = Math.max(0, defenseValue - reductionAmount);
    }
    
    public void reduceDodgeChance(double reductionAmount) {
        dodgeChance = Math.max(0, dodgeChance - reductionAmount);
    }
    
    public void displayBattleInfo() {
        System.out.println(Color.RED + characterName + Color.RESET + " [HP:" + Color.BOLD_RED + currentHealth + Color.RESET + " DMG:" + baseDamage + " DEF:" + defenseValue + " DODGE:" + String.format("%.1f", dodgeChance) + "%]");
    }
    
    public abstract String getMonsterType();
    
    // Getters
    public int getBaseDamage() { return baseDamage; }
    public int getDefenseValue() { return defenseValue; }
    public double getDodgeChance() { return dodgeChance; }
    public boolean isDefeated() { return isDefeated; }
    
    @Override
    public boolean isAlive() {
        return !isDefeated && currentHealth > 0;
    }
}