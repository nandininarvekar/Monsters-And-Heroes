// HeroParty.java - Manages the party of heroes
import java.util.*;

public class HeroParty {
    private List<Hero> heroes;
    private int currentRow;
    private int currentColumn;
    
    public HeroParty(List<Hero> heroes) {
        this.heroes = heroes;
        this.currentRow = 0;
        this.currentColumn = 0;
    }
    
    public boolean hasAliveHeroes() {
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                return true;
            }
        }
        return false;
    }
    
    public int getAliveHeroCount() {
        int count = 0;
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                count++;
            }
        }
        return count;
    }
    
    public List<Hero> getAliveHeroes() {
        List<Hero> aliveHeroes = new ArrayList<>();
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                aliveHeroes.add(hero);
            }
        }
        return aliveHeroes;
    }
    
    public int getHighestLevel() {
        int maxLevel = 1;
        for (Hero hero : heroes) {
            if (hero.getLevel() > maxLevel) {
                maxLevel = hero.getLevel();
            }
        }
        return maxLevel;
    }
    
    public void reviveAllHeroes() {
        for (Hero hero : heroes) {
            if (hero.hasFainted()) {
                hero.revive();
            }
        }
    }
    
    public void regenerateAll() {
        for (Hero hero : heroes) {
            hero.regenerate();
        }
    }
    
    public void setPosition(int row, int col) {
        this.currentRow = row;
        this.currentColumn = col;
    }
    
    // Getters
    public List<Hero> getHeroes() { return heroes; }
    public int getCurrentRow() { return currentRow; }
    public int getCurrentColumn() { return currentColumn; }
}