// Spirit.java - Monster with increased dodge ability
public class Spirit extends Monster {
    private static final double DODGE_MULTIPLIER = 1.0;
    
    public Spirit(String name, int level, int damage, int defense, double dodgeChance) {
        super(name, level, damage, defense, dodgeChance);
        applySpiritBonus();
    }
    
    private void applySpiritBonus() {
        dodgeChance = dodgeChance * DODGE_MULTIPLIER;
    }
    
    @Override
    public String getMonsterType() {
        return "Spirit";
    }
}