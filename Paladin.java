// Paladin.java - Paladin hero class favored in Strength and Dexterity
public class Paladin extends Hero {
    public Paladin(String name, int level, int mana, int strength, int dexterity, int agility, int gold, int experience) {
        super(name, level, mana, strength, dexterity, agility, gold, experience);
    }
    
    @Override
    protected void applyFavoredSkillBonus() {
        strength = (int) (strength * (1 + FAVORED_SKILL_BONUS));
        dexterity = (int) (dexterity * (1 + FAVORED_SKILL_BONUS));
    }
    
    @Override
    protected String getClassName() {
        return "Paladin";
    }
}