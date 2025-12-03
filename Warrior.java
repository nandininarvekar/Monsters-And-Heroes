// Warrior.java - Warrior hero class favored in Strength and Agility
public class Warrior extends Hero {
    public Warrior(String name, int level, int mana, int strength, int dexterity, int agility, int gold, int experience) {
        super(name, level, mana, strength, dexterity, agility, gold, experience);
    }
    
    @Override
    protected void applyFavoredSkillBonus() {
        strength = (int) (strength * (1 + FAVORED_SKILL_BONUS));
        agility = (int) (agility * (1 + FAVORED_SKILL_BONUS));
    }
    
    @Override
    protected String getClassName() {
        return "Warrior";
    }
}