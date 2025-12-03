// Dragon.java - Monster with increased base damage
public class Dragon extends Monster {
    private static final double DAMAGE_MULTIPLIER = 1.0;
    
    public Dragon(String name, int level, int damage, int defense, double dodgeChance) {
        super(name, level, damage, defense, dodgeChance);
        applyDragonBonus();
    }
    
    private void applyDragonBonus() {
        baseDamage = (int) (baseDamage * DAMAGE_MULTIPLIER);
    }
    
    @Override
    public String getMonsterType() {
        return "Dragon";
    }
}