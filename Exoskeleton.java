// Exoskeleton.java - Monster with increased defense
public class Exoskeleton extends Monster {
    private static final double DEFENSE_MULTIPLIER = 1.0;
    
    public Exoskeleton(String name, int level, int damage, int defense, double dodgeChance) {
        super(name, level, damage, defense, dodgeChance);
        applyExoskeletonBonus();
    }
    
    private void applyExoskeletonBonus() {
        defenseValue = (int) (defenseValue * DEFENSE_MULTIPLIER);
    }
    
    @Override
    public String getMonsterType() {
        return "Exoskeleton";
    }
}