// LightningSpell.java - Lightning spell that reduces monster dodge chance
public class LightningSpell extends Spell {
    private static final double DODGE_REDUCTION_RATE = 0.1;
    
    public LightningSpell(String name, int  cost, int level, int damage, int mana) {
        super(name,  cost, level, damage, mana, "Lightning");
    }
    
    @Override
    public void applyEffect(Monster target) {
        double reduction = target.getDodgeChance() * DODGE_REDUCTION_RATE;
        target.reduceDodgeChance(reduction);
        System.out.println(target.getName() + "'s dodge chance reduced by " + String.format("%.1f", reduction));
    }
}
