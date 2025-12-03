// DataLoader.java - Loads attributes related data from text files
// Reads all the inputs from the txt files
import java.io.*;
import java.util.*;

public class DataLoader {
    
    public List<Hero> loadWarriors() {
        List<Hero> warriors = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Warriors.txt"))) {
            String line;
            reader.readLine(); 
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 7) {
                    String name = parts[0].replace("_", " ");
                    int mana = Integer.parseInt(parts[1]);
                    int strength = Integer.parseInt(parts[2]);
                    int agility = Integer.parseInt(parts[3]);
                    int dexterity = Integer.parseInt(parts[4]);
                    int gold = Integer.parseInt(parts[5]);
                    int experience = Integer.parseInt(parts[6]);
                    
                    warriors.add(new Warrior(name, 1, mana, strength, dexterity, agility, gold, experience));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading Warriors.txt: " + e.getMessage());
            warriors.add(new Warrior("Default Warrior", 1, 100, 700, 600, 500, 2500, 7));
        }
        
        return warriors;
    }
    
    public List<Hero> loadSorcerers() {
        List<Hero> sorcerers = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Sorcerers.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 7) {
                    String name = parts[0].replace("_", " ");
                    int mana = Integer.parseInt(parts[1]);
                    int strength = Integer.parseInt(parts[2]);
                    int agility = Integer.parseInt(parts[3]);
                    int dexterity = Integer.parseInt(parts[4]);
                    int gold = Integer.parseInt(parts[5]);
                    int experience = Integer.parseInt(parts[6]);
                    
                    sorcerers.add(new Sorcerer(name, 1, mana, strength, dexterity, agility, gold, experience));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading Sorcerers.txt: " + e.getMessage());
            sorcerers.add(new Sorcerer("Default Sorcerer", 1, 900, 800, 650, 500, 2500, 5));
        }
        
        return sorcerers;
    }
    
    public List<Hero> loadPaladins() {
        List<Hero> paladins = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Paladins.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 7) {
                    String name = parts[0].replace("_", " ");
                    int mana = Integer.parseInt(parts[1]);
                    int strength = Integer.parseInt(parts[2]);
                    int agility = Integer.parseInt(parts[3]);
                    int dexterity = Integer.parseInt(parts[4]);
                    int gold = Integer.parseInt(parts[5]);
                    int experience = Integer.parseInt(parts[6]);
                    
                    paladins.add(new Paladin(name, 1, mana, strength, dexterity, agility, gold, experience));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading Paladins.txt: " + e.getMessage());
            paladins.add(new Paladin("Default Paladin", 1, 300, 750, 700, 650, 2500, 7));
        }
        
        return paladins;
    }
    
    public List<Weapon> loadWeapons() {
        List<Weapon> weapons = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Weaponry.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 5) {
                    String name = parts[0].replace("_", " ");
                    int price = Integer.parseInt(parts[1]);
                    int level = Integer.parseInt(parts[2]);
                    int damage = Integer.parseInt(parts[3]);
                    int hands = Integer.parseInt(parts[4]);
                    
                    weapons.add(new Weapon(name, price, level, damage, hands));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading Weaponry.txt: " + e.getMessage());
            weapons.add(new Weapon("Sword", 500, 1, 800, 1));
            weapons.add(new Weapon("Bow", 300, 2, 500, 2));
        }
        
        return weapons;
    }
    
    public List<Armor> loadArmor() {
        List<Armor> armors = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Armory.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 4) {
                    String name = parts[0].replace("_", " ");
                    int price = Integer.parseInt(parts[1]);
                    int level = Integer.parseInt(parts[2]);
                    int defense = Integer.parseInt(parts[3]);
                    
                    armors.add(new Armor(name, price, level, defense));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading Armory.txt: " + e.getMessage());
            armors.add(new Armor("Platinum Shield", 150, 1, 200));
            armors.add(new Armor("Breastplate", 350, 3, 600));
        }
        
        return armors;
    }
    
    public List<Potion> loadPotions() {
        List<Potion> potions = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Potions.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 4) {
                    String name = parts[0].replace("_", " ");
                    int price = Integer.parseInt(parts[1]);
                    int level = Integer.parseInt(parts[2]);
                    int effect = Integer.parseInt(parts[3]);
                    
                    StringBuilder attribute = new StringBuilder();
                    for (int i = 4; i < parts.length; i++) {
                        if (i > 4) attribute.append(" ");
                        attribute.append(parts[i]);
                    }
                    
                    potions.add(new Potion(name, price, level, effect, attribute.toString()));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading Potions.txt: " + e.getMessage());
            potions.add(new Potion("Healing Potion", 250, 1, 100, "Health"));
            potions.add(new Potion("Mana Potion", 350, 2, 100, "Mana"));
        }
        
        return potions;
    }
    
    public List<Spell> loadIceSpells() {
        List<Spell> spells = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("IceSpells.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 5) {
                    String name = parts[0].replace("_", " ");
                    int price = Integer.parseInt(parts[1]);
                    int level = Integer.parseInt(parts[2]);
                    int damage = Integer.parseInt(parts[3]);
                    int mana = Integer.parseInt(parts[4]);
                    
                    spells.add(new IceSpell(name, price, level, damage, mana));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading IceSpells.txt: " + e.getMessage());
            spells.add(new IceSpell("Ice Blade", 250, 1, 450, 100));
        }
        
        return spells;
    }
    
    public List<Spell> loadFireSpells() {
        List<Spell> spells = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("FireSpells.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 5) {
                    String name = parts[0].replace("_", " ");
                    int price = Integer.parseInt(parts[1]);
                    int level = Integer.parseInt(parts[2]);
                    int damage = Integer.parseInt(parts[3]);
                    int mana = Integer.parseInt(parts[4]);
                    
                    spells.add(new FireSpell(name, price, level, damage, mana));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading FireSpells.txt: " + e.getMessage());
            spells.add(new FireSpell("Breath of Fire", 350, 1, 450, 100));
        }
        
        return spells;
    }
    
    public List<Spell> loadLightningSpells() {
        List<Spell> spells = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("LightningSpells.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 5) {
                    String name = parts[0].replace("_", " ");
                    int price = Integer.parseInt(parts[1]);
                    int level = Integer.parseInt(parts[2]);
                    int damage = Integer.parseInt(parts[3]);
                    int mana = Integer.parseInt(parts[4]);
                    
                    spells.add(new LightningSpell(name, price, level, damage, mana));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading LightningSpells.txt: " + e.getMessage());
            spells.add(new LightningSpell("Lightning Dagger", 400, 1, 500, 150));
        }
        
        return spells;
    }
    
    public List<Spell> loadAllSpells() {
        List<Spell> allSpells = new ArrayList<>();
        allSpells.addAll(loadIceSpells());
        allSpells.addAll(loadFireSpells());
        allSpells.addAll(loadLightningSpells());
        return allSpells;
    }
    
    public List<Dragon> loadDragons() {
        List<Dragon> dragons = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Dragons.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 5) {
                    String name = parts[0].replace("_", " ").replace("-", " ");
                    int level = Integer.parseInt(parts[1]);
                    int damage = Integer.parseInt(parts[2]);
                    int defense = Integer.parseInt(parts[3]);
                    double dodge = Double.parseDouble(parts[4]);
                    
                    dragons.add(new Dragon(name, level, damage, defense, dodge));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading Dragons.txt: " + e.getMessage());
            dragons.add(new Dragon("Red Dragon", 1, 100, 200, 10));
        }
        
        return dragons;
    }
    
    public List<Exoskeleton> loadExoskeletons() {
        List<Exoskeleton> exoskeletons = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Exoskeletons.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 5) {
                    String name = parts[0].replace("_", " ").replace("-", " ");
                    int level = Integer.parseInt(parts[1]);
                    int damage = Integer.parseInt(parts[2]);
                    int defense = Integer.parseInt(parts[3]);
                    double dodge = Double.parseDouble(parts[4]);
                    
                    exoskeletons.add(new Exoskeleton(name, level, damage, defense, dodge));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading Exoskeletons.txt: " + e.getMessage());
            exoskeletons.add(new Exoskeleton("Giant Bug", 1, 150, 250, 15));
        }
        
        return exoskeletons;
    }
    
    public List<Spirit> loadSpirits() {
        List<Spirit> spirits = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Spirits.txt"))) {
            String line;
            reader.readLine(); //  
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                if (parts.length >= 5) {
                    String name = parts[0].replace("_", " ").replace("-", " ");
                    int level = Integer.parseInt(parts[1]);
                    int damage = Integer.parseInt(parts[2]);
                    int defense = Integer.parseInt(parts[3]);
                    double dodge = Double.parseDouble(parts[4]);
                    
                    spirits.add(new Spirit(name, level, damage, defense, dodge));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading Spirits.txt: " + e.getMessage());
            spirits.add(new Spirit("Ghost", 1, 100, 100, 50));
        }
        
        return spirits;
    }
    
    public Monster loadRandomMonster(int heroLevel) {
        int monsterType = (int) (Math.random() * 3);
        
        List<? extends Monster> monsterList;
        
        switch (monsterType) {
            case 0:
                monsterList = loadDragons();
                break;
            case 1:
                monsterList = loadExoskeletons();
                break;
            default:
                monsterList = loadSpirits();
                break;
        }
        
        List<Monster> suitableMonsters = new ArrayList<>();
        for (Monster monster : monsterList) {
            if (Math.abs(monster.getLevel() - heroLevel) <= 2) {
                suitableMonsters.add(monster);
            }
        }
        
        if (suitableMonsters.isEmpty()) {
            if (!monsterList.isEmpty()) {
                Monster monster = monsterList.get((int) (Math.random() * monsterList.size()));
                return scaleMonster(monster, heroLevel);
            }
        } else {
            return suitableMonsters.get((int) (Math.random() * suitableMonsters.size()));
        }
        
        return new Dragon("Default Dragon", heroLevel, 100, 200, 10);
    }
    
    private Monster scaleMonster(Monster original, int targetLevel) {
        String name = original.getName();
        int damage = original.getBaseDamage() * targetLevel / Math.max(1, original.getLevel());
        int defense = original.getDefenseValue() * targetLevel / Math.max(1, original.getLevel());
        double dodge = original.getDodgeChance();
        
        if (original instanceof Dragon) {
            return new Dragon(name, targetLevel, damage, defense, dodge);
        } else if (original instanceof Exoskeleton) {
            return new Exoskeleton(name, targetLevel, damage, defense, dodge);
        } else {
            return new Spirit(name, targetLevel, damage, defense, dodge);
        }
    }
}