// FireSpell.java - Fire spell that reduces monster defense
public class FireSpell extends Spell {
    private static final double DEFENSE_REDUCTION_RATE = 0.1;
    
    public FireSpell(String name, int cost, int level, int damage, int mana) {
        super(name, cost, level, damage, mana, "Fire");
    }
    
    @Override
    public void applyEffect(Monster target) {
        int reduction = (int) (target.getDefenseValue() * DEFENSE_REDUCTION_RATE);
        target.reduceDefense(reduction);
        System.out.println(target.getName() + "'s defense reduced by " + reduction);
    }
}