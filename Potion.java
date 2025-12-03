// Potion.java - Potion item class
public class Potion extends Item {
    private int effectAmount;
    private String attributeAffected;
    
    public Potion(String name, int cost, int level, int effect, String attribute) {
        super(name, cost, level);
        this.effectAmount = effect;
        this.attributeAffected = attribute;
        this.remainingUses = 1; //single use
    }
    
    public void applyEffect(Hero hero) {
        String[] attributes = attributeAffected.split("/");
        
        for (String attr : attributes) {
            String trimmedAttr = attr.trim();
            
            switch (trimmedAttr.toLowerCase()) {
                case "health":
                    hero.setCurrentHealth(hero.getCurrentHealth() + effectAmount);
                    System.out.println(hero.getName() + " recovered " + effectAmount + " HP!");
                    break;

                case "mana":
                    hero.setCurrentMana(hero.getCurrentMana() + effectAmount);
                    System.out.println(hero.getName() + " recovered " + effectAmount + " Mana!");
                    break;

                case "strength":
                    hero.setStrength(hero.getStrength() + effectAmount);
                    System.out.println(hero.getName() + "'s Strength increased by " + effectAmount + "!");
                    break;

                case "dexterity":
                    hero.setDexterity(hero.getDexterity() + effectAmount);
                    System.out.println(hero.getName() + "'s Dexterity increased by " + effectAmount + "!");
                    break;

                case "agility":
                    hero.setAgility(hero.getAgility() + effectAmount);
                    System.out.println(hero.getName() + "'s Agility increased by " + effectAmount + "!");
                    break;

                case "all health":
                case "all":
                    // Apply to all stats
                    hero.setCurrentHealth(hero.getCurrentHealth() + effectAmount);
                    hero.setCurrentMana(hero.getCurrentMana() + effectAmount);
                    hero.setStrength(hero.getStrength() + effectAmount);
                    hero.setDexterity(hero.getDexterity() + effectAmount);
                    hero.setAgility(hero.getAgility() + effectAmount);
                    System.out.println(hero.getName() + "'s all stats increased by " + effectAmount + "!");
                    break;
            }
        }
        
        use();
    }
    
    @Override
    public void displayInfo() {
        System.out.println(itemName + " | Price: " + itemPrice + " | Level: " + requiredLevel + " | Effect: +" + effectAmount + " " + attributeAffected);
    }
    
    public int getEffectAmount() { return effectAmount; }
    public String getAttributeAffected() { return attributeAffected; }
}