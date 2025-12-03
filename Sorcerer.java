// Sorcerer.java - Sorcerer hero class favored in Dexterity and Agility
public class Sorcerer extends Hero {
    public Sorcerer(String name, int level, int mana, int strength, int dexterity, int agility, int gold, int experience) {
        super(name, level, mana, strength, dexterity, agility, gold, experience);
    }
    
    @Override
    protected void applyFavoredSkillBonus() {
        dexterity = (int) (dexterity * (1 + FAVORED_SKILL_BONUS));
        agility = (int) (agility * (1 + FAVORED_SKILL_BONUS));
    }
    
    @Override
    protected String getClassName() {
        return "Sorcerer";
    }
}