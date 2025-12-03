// IceSpell.java - Ice spell that reduces monster damage
public class IceSpell extends Spell {
    private static final double DAMAGE_REDUCTION_RATE = 0.1;
    
    public IceSpell(String name, int  cost, int level, int damage, int mana) {
        super(name,  cost, level, damage, mana, "Ice");
    }
    
    @Override
    public void applyEffect(Monster target) {
        int reduction = (int) (target.getBaseDamage() * DAMAGE_REDUCTION_RATE);
        target.reduceBaseDamage(reduction);
        System.out.println(target.getName() + "'s damage reduced by " + reduction + "!");
    }
}