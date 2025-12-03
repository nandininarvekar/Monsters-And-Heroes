# CS611 - Assignment 4
## LEGENDS: MONSTERS AND HEROES
### Readme.md

----------------------------------------------------

- Name: Nandini Nandan Narvekar
- Email: nnandini@bu.edu
- Student ID: U25345416

----------------------------------------------------

### File Description

- Tile class - Abstract class -> extended to make Inaccessible, Market and Common tiles classes
- Character class - abstract class extended to make heroes and monsters classes
- heros has sorcerers, paladins and warrior classes extended from itself
- monsters extended to exoskeleton, dragon and spirit classes
Battle.java has battle play logic
- MonstersandHeroesgame has game logic extended from game class
- games triggered through gamemanager class
- market and marketinteraction handle logic of buy sell items etc
-inventory displayed whenever player ask for it 
- hero handles hero attributes and play
- heroparty makes up the group of heroes playing the game
- spells extended to for Fire, Ice and Lightning spell
- abstract class item extended to make armour, potions and weapon classes
- Commandline colours added so that player easily nderstands the gameplay

## How to compile and run

- Navigate to your prefered directory on terminal
- Run the following instructions

javac *.java

java Main

## Input/Output: Example
```

Output 1

===========================================
   LEGENDS: MONSTERS AND HEROES
===========================================

Welcome to the Legends game!
Lead a party of heroes against monsters

----- Main Menu -----
1. Play Legends: Monsters and Heroes
2. View Game Instructions
3. Exit

Enter your choice (1-3): 1
Welcome, Player!

CONTROLS:
  W/w - Move Up
  A/a - Move Left
  S/s - Move Down
  D/d - Move Right
  M/m - Enter Market (when on market tile)
  I/i - Show Hero Information
  P/p - Open Inventory
  Q/q - Quit Game

How many heroes will join your party? (1-3):
Enter choice (1-3): 3

Choosing Hero 1:

Select hero class:
1. Warrior (favored in Strength and Agility)
2. Sorcerer (favored in Dexterity and Agility)
3. Paladin (favored in Strength and Dexterity)
Enter choice (1-3): 1

Available Heroes:
1. Gaerdal Ironhand [STR:700 DEX:600 AGI:500 MANA:100]
2. Sehanine Monnbow [STR:700 DEX:500 AGI:800 MANA:600]
3. Muamman Duathall [STR:900 DEX:750 AGI:500 MANA:300]
4. Flandal Steelskin [STR:750 DEX:700 AGI:650 MANA:200]
5. Undefeated Yoj [STR:800 DEX:700 AGI:400 MANA:400]
6. Eunoia Cyn [STR:700 DEX:600 AGI:800 MANA:400]
Enter choice (1-6): 1
Gaerdal Ironhand has joined your party!

Choosing Hero 2:

Select hero class:
1. Warrior (favored in Strength and Agility)
2. Sorcerer (favored in Dexterity and Agility)
3. Paladin (favored in Strength and Dexterity)
Enter choice (1-3): 2

Available Heroes:
1. Rillifane Rallathil [STR:750 DEX:500 AGI:450 MANA:1300]
2. Segojan Earthcaller [STR:800 DEX:650 AGI:500 MANA:900]
3. Reign Havoc [STR:800 DEX:800 AGI:800 MANA:800]
4. Reverie Ashels [STR:800 DEX:400 AGI:700 MANA:900]
5. Kalabar [STR:850 DEX:600 AGI:400 MANA:800]
6. Skye Soar [STR:700 DEX:500 AGI:400 MANA:1000]
Enter choice (1-6): 2
Segojan Earthcaller has joined your party!

Choosing Hero 3:

Select hero class:
1. Warrior (favored in Strength and Agility)
2. Sorcerer (favored in Dexterity and Agility)
3. Paladin (favored in Strength and Dexterity)
Enter choice (1-3): 3

Available Heroes:
1. Parzival [STR:750 DEX:700 AGI:650 MANA:300]
2. Sehanine Moonbow [STR:750 DEX:700 AGI:700 MANA:300]
3. Skoraeus Stonebones [STR:650 DEX:350 AGI:600 MANA:250]
4. Garl Glittergold [STR:600 DEX:400 AGI:500 MANA:100]
5. Amaryllis Astra [STR:500 DEX:500 AGI:500 MANA:500]
6. Caliber Heist [STR:400 DEX:400 AGI:400 MANA:400]
Enter choice (1-6): 3
Skoraeus Stonebones has joined your party!

Enter size of world (enter a single integer to define edge length of square world): 8

Generating world...
World created! Your adventure begins now.
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | H | M | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | _ | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7   

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
m
You are not at a market!

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
d
Party moved successfully.
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | H | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | _ | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common
You've arrived at a market! Press M to enter.

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
m

========== WELCOME TO THE MARKET ==========
Heroes may buy and sell items individually.

1. Buy Items
2. Sell Items
3. Repair Items
4. Exit Market
Enter choice (1-4): 1

Select a hero:
1. Gaerdal Ironhand [Gold: 1354]
2. Segojan Earthcaller [Gold: 2500]
3. Skoraeus Stonebones [Gold: 2500]
4. Cancel
Enter choice (1-4): 1

===== MARKET INVENTORY =====
1. Sword | Price: 500 | Level: 1 | Damage: 800 | Hands: 1 | Uses: 5
2. Dagger | Price: 200 | Level: 1 | Damage: 250 | Hands: 1 | Uses: 5
3. Scythe | Price: 1000 | Level: 6 | Damage: 1100 | Hands: 2 | Uses: 5
4. Guardian Angel | Price: 1000 | Level: 10 | Defense: 1000 | Uses: 5
5. Full Body Armor | Price: 1000 | Level: 8 | Defense: 1100 | Uses: 5
6. Healing Potion | Price: 250 | Level: 1 | Effect: +100 Health
7. Ambrosia | Price: 1000 | Level: 8 | Effect: +150 All Health/Mana/Strength/Dexterity/Defense/Agility
8. Magic Potion | Price: 350 | Level: 2 | Effect: +100 Mana
9. Strength Potion | Price: 200 | Level: 1 | Effect: +75 Strength
10. Frost Blizzard (Ice) | Price: 750 | Level: 5 | Damage: 850 | Mana: 350 | Uses: 3
11. Ice Blade (Ice) | Price: 250 | Level: 1 | Damage: 450 | Mana: 100 | Uses: 3
12. Snow Cannon (Ice) | Price: 500 | Level: 2 | Damage: 650 | Mana: 250 | Uses: 3
13. Cancel

Gaerdal Ironhand has 1354 gold.
Enter choice (1-13): 1
Gaerdal Ironhand purchased Sword!

1. Buy Items
2. Sell Items
3. Repair Items
4. Exit Market
Enter choice (1-4): 1

Select a hero:
1. Gaerdal Ironhand [Gold: 854]
2. Segojan Earthcaller [Gold: 2500]
3. Skoraeus Stonebones [Gold: 2500]
4. Cancel
Enter choice (1-4): 2

===== MARKET INVENTORY =====
1. Dagger | Price: 200 | Level: 1 | Damage: 250 | Hands: 1 | Uses: 5
2. Scythe | Price: 1000 | Level: 6 | Damage: 1100 | Hands: 2 | Uses: 5
3. Guardian Angel | Price: 1000 | Level: 10 | Defense: 1000 | Uses: 5
4. Full Body Armor | Price: 1000 | Level: 8 | Defense: 1100 | Uses: 5
5. Healing Potion | Price: 250 | Level: 1 | Effect: +100 Health
6. Ambrosia | Price: 1000 | Level: 8 | Effect: +150 All Health/Mana/Strength/Dexterity/Defense/Agility
7. Magic Potion | Price: 350 | Level: 2 | Effect: +100 Mana
8. Strength Potion | Price: 200 | Level: 1 | Effect: +75 Strength
9. Frost Blizzard (Ice) | Price: 750 | Level: 5 | Damage: 850 | Mana: 350 | Uses: 3
10. Ice Blade (Ice) | Price: 250 | Level: 1 | Damage: 450 | Mana: 100 | Uses: 3
11. Snow Cannon (Ice) | Price: 500 | Level: 2 | Damage: 650 | Mana: 250 | Uses: 3
12. Cancel

Segojan Earthcaller has 2500 gold.
Enter choice (1-12): 1
Segojan Earthcaller purchased Dagger!

1. Buy Items
2. Sell Items
3. Repair Items
4. Exit Market
Enter choice (1-4): 1

Select a hero:
1. Gaerdal Ironhand [Gold: 854]
2. Segojan Earthcaller [Gold: 2300]
3. Skoraeus Stonebones [Gold: 2500]
4. Cancel
Enter choice (1-4): 3

===== MARKET INVENTORY =====
1. Scythe | Price: 1000 | Level: 6 | Damage: 1100 | Hands: 2 | Uses: 5
2. Guardian Angel | Price: 1000 | Level: 10 | Defense: 1000 | Uses: 5
3. Full Body Armor | Price: 1000 | Level: 8 | Defense: 1100 | Uses: 5
4. Healing Potion | Price: 250 | Level: 1 | Effect: +100 Health
5. Ambrosia | Price: 1000 | Level: 8 | Effect: +150 All Health/Mana/Strength/Dexterity/Defense/Agility
6. Magic Potion | Price: 350 | Level: 2 | Effect: +100 Mana
7. Strength Potion | Price: 200 | Level: 1 | Effect: +75 Strength
8. Frost Blizzard (Ice) | Price: 750 | Level: 5 | Damage: 850 | Mana: 350 | Uses: 3
9. Ice Blade (Ice) | Price: 250 | Level: 1 | Damage: 450 | Mana: 100 | Uses: 3
10. Snow Cannon (Ice) | Price: 500 | Level: 2 | Damage: 650 | Mana: 250 | Uses: 3
11. Cancel

Skoraeus Stonebones has 2500 gold.
Enter choice (1-11): 4
Skoraeus Stonebones purchased Healing Potion!

1. Buy Items
2. Sell Items
3. Repair Items
4. Exit Market
Enter choice (1-4): 4
Thank you for visiting!
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | H | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | _ | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
d
Party moved successfully.
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | M | H | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | _ | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7   

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common
You've arrived at a market! Press M to enter.

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
s
Party moved successfully.
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | M | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | H | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common

!!! MONSTERS APPEAR !!!

========== BATTLE BEGINS ==========

--- Heroes ---
Gaerdal Ironhand [HP:100 MP:100]
Segojan Earthcaller [HP:100 MP:900]
Skoraeus Stonebones [HP:100 MP:250]

--- Monsters ---
Natsunomeryu [HP:100 DMG:100 DEF:200 DODGE:10.0%]
Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]

===== ROUND 1 =====

--- HEROES' TURN ---

Gaerdal Ironhand's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1

Select target:
1. Natsunomeryu [HP:100 DMG:100 DEF:200 DODGE:10.0%]
2. Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
3. Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]
Enter choice (1-3): 1
Natsunomeryu has been defeated!
Gaerdal Ironhand attacked Natsunomeryu for 700 damage!

Segojan Earthcaller's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1

Select target:
1. Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
2. Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]
Enter choice (1-2): 1
Desghidorrah dodged the attack!

Skoraeus Stonebones's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 3

Available Potions:
1. Healing Potion | Price: 250 | Level: 1 | Effect: +100 Health
2. Cancel (attack instead)
Enter choice (1-2): 1
Skoraeus Stonebones recovered 100 HP!

--- MONSTERS' TURN ---
Segojan Earthcaller dodged Desghidorrah's attack!
Skoraeus Stonebones dodged Andrealphus's attack!

Heroes regenerate 10% HP and Mana!

===== ROUND 2 =====

--- HEROES' TURN ---

Gaerdal Ironhand's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1

Select target:
1. Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
2. Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]
Enter choice (1-2): 1
Desghidorrah dodged the attack!

Segojan Earthcaller's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1

Select target:
1. Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
2. Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]
Enter choice (1-2): 1
Desghidorrah has been defeated!
Segojan Earthcaller attacked Desghidorrah for 800 damage!

Skoraeus Stonebones's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1
Andrealphus dodged the attack!

--- MONSTERS' TURN ---
Skoraeus Stonebones dodged Andrealphus's attack!

Heroes regenerate 10% HP and Mana!

===== ROUND 3 =====

--- HEROES' TURN ---

Gaerdal Ironhand's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1
Andrealphus dodged the attack!

Segojan Earthcaller's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1
Andrealphus has been defeated!
Segojan Earthcaller attacked Andrealphus for 800 damage!

========== BATTLE ENDED ==========
*** VICTORY! ***

=== REWARDS ===
Experience: 6 per hero (only alive heroes)
Gold: 600 per hero (only alive heroes)
Gaerdal Ironhand gained 6 experience!
*** Gaerdal Ironhand leveled up to level 2! ***
Stats increased!
Gaerdal Ironhand received rewards!
Segojan Earthcaller gained 6 experience!
*** Segojan Earthcaller leveled up to level 2! ***
Stats increased!
Segojan Earthcaller received rewards!
Skoraeus Stonebones gained 6 experience!
*** Skoraeus Stonebones leveled up to level 2! ***
Stats increased!
Skoraeus Stonebones received rewards!
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | M | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | H | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):



Output 2

===========================================
   LEGENDS: MONSTERS AND HEROES
===========================================

Welcome to the Legends game!
Lead a party of heroes against monsters

----- Main Menu -----
1. Play Legends: Monsters and Heroes
2. View Game Instructions
3. Exit

Enter your choice (1-3): 1
Welcome, Player!

CONTROLS:
  W/w - Move Up
  A/a - Move Left
  S/s - Move Down
  D/d - Move Right
  M/m - Enter Market (when on market tile)
  I/i - Show Hero Information
  P/p - Open Inventory
  Q/q - Quit Game

How many heroes will join your party? (1-3):
Enter choice (1-3): 3

Choosing Hero 1:

Select hero class:
1. Warrior (favored in Strength and Agility)
2. Sorcerer (favored in Dexterity and Agility)
3. Paladin (favored in Strength and Dexterity)
Enter choice (1-3): 1

Available Heroes:
1. Gaerdal Ironhand [STR:700 DEX:600 AGI:500 MANA:100]
2. Sehanine Monnbow [STR:700 DEX:500 AGI:800 MANA:600]
3. Muamman Duathall [STR:900 DEX:750 AGI:500 MANA:300]
4. Flandal Steelskin [STR:750 DEX:700 AGI:650 MANA:200]
5. Undefeated Yoj [STR:800 DEX:700 AGI:400 MANA:400]
6. Eunoia Cyn [STR:700 DEX:600 AGI:800 MANA:400]
Enter choice (1-6): 1
Gaerdal Ironhand has joined your party!

Choosing Hero 2:

Select hero class:
1. Warrior (favored in Strength and Agility)
2. Sorcerer (favored in Dexterity and Agility)
3. Paladin (favored in Strength and Dexterity)
Enter choice (1-3): 2

Available Heroes:
1. Rillifane Rallathil [STR:750 DEX:500 AGI:450 MANA:1300]
2. Segojan Earthcaller [STR:800 DEX:650 AGI:500 MANA:900]
3. Reign Havoc [STR:800 DEX:800 AGI:800 MANA:800]
4. Reverie Ashels [STR:800 DEX:400 AGI:700 MANA:900]
5. Kalabar [STR:850 DEX:600 AGI:400 MANA:800]
6. Skye Soar [STR:700 DEX:500 AGI:400 MANA:1000]
Enter choice (1-6): 2
Segojan Earthcaller has joined your party!

Choosing Hero 3:

Select hero class:
1. Warrior (favored in Strength and Agility)
2. Sorcerer (favored in Dexterity and Agility)
3. Paladin (favored in Strength and Dexterity)
Enter choice (1-3): 3

Available Heroes:
1. Parzival [STR:750 DEX:700 AGI:650 MANA:300]
2. Sehanine Moonbow [STR:750 DEX:700 AGI:700 MANA:300]
3. Skoraeus Stonebones [STR:650 DEX:350 AGI:600 MANA:250]
4. Garl Glittergold [STR:600 DEX:400 AGI:500 MANA:100]
5. Amaryllis Astra [STR:500 DEX:500 AGI:500 MANA:500]
6. Caliber Heist [STR:400 DEX:400 AGI:400 MANA:400]
Enter choice (1-6): 3
Skoraeus Stonebones has joined your party!

Enter size of world (enter a single integer to define edge length of square world): 8

Generating world...
World created! Your adventure begins now.
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | H | M | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | _ | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7   

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
m
You are not at a market!

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
d
Party moved successfully.
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | H | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | _ | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common
You've arrived at a market! Press M to enter.

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
m

========== WELCOME TO THE MARKET ==========
Heroes may buy and sell items individually.

1. Buy Items
2. Sell Items
3. Repair Items
4. Exit Market
Enter choice (1-4): 1

Select a hero:
1. Gaerdal Ironhand [Gold: 1354]
2. Segojan Earthcaller [Gold: 2500]
3. Skoraeus Stonebones [Gold: 2500]
4. Cancel
Enter choice (1-4): 1

===== MARKET INVENTORY =====
1. Sword | Price: 500 | Level: 1 | Damage: 800 | Hands: 1 | Uses: 5
2. Dagger | Price: 200 | Level: 1 | Damage: 250 | Hands: 1 | Uses: 5
3. Scythe | Price: 1000 | Level: 6 | Damage: 1100 | Hands: 2 | Uses: 5
4. Guardian Angel | Price: 1000 | Level: 10 | Defense: 1000 | Uses: 5
5. Full Body Armor | Price: 1000 | Level: 8 | Defense: 1100 | Uses: 5
6. Healing Potion | Price: 250 | Level: 1 | Effect: +100 Health
7. Ambrosia | Price: 1000 | Level: 8 | Effect: +150 All Health/Mana/Strength/Dexterity/Defense/Agility
8. Magic Potion | Price: 350 | Level: 2 | Effect: +100 Mana
9. Strength Potion | Price: 200 | Level: 1 | Effect: +75 Strength
10. Frost Blizzard (Ice) | Price: 750 | Level: 5 | Damage: 850 | Mana: 350 | Uses: 3
11. Ice Blade (Ice) | Price: 250 | Level: 1 | Damage: 450 | Mana: 100 | Uses: 3
12. Snow Cannon (Ice) | Price: 500 | Level: 2 | Damage: 650 | Mana: 250 | Uses: 3
13. Cancel

Gaerdal Ironhand has 1354 gold.
Enter choice (1-13): 1
Gaerdal Ironhand purchased Sword!

1. Buy Items
2. Sell Items
3. Repair Items
4. Exit Market
Enter choice (1-4): 1

Select a hero:
1. Gaerdal Ironhand [Gold: 854]
2. Segojan Earthcaller [Gold: 2500]
3. Skoraeus Stonebones [Gold: 2500]
4. Cancel
Enter choice (1-4): 2

===== MARKET INVENTORY =====
1. Dagger | Price: 200 | Level: 1 | Damage: 250 | Hands: 1 | Uses: 5
2. Scythe | Price: 1000 | Level: 6 | Damage: 1100 | Hands: 2 | Uses: 5
3. Guardian Angel | Price: 1000 | Level: 10 | Defense: 1000 | Uses: 5
4. Full Body Armor | Price: 1000 | Level: 8 | Defense: 1100 | Uses: 5
5. Healing Potion | Price: 250 | Level: 1 | Effect: +100 Health
6. Ambrosia | Price: 1000 | Level: 8 | Effect: +150 All Health/Mana/Strength/Dexterity/Defense/Agility
7. Magic Potion | Price: 350 | Level: 2 | Effect: +100 Mana
8. Strength Potion | Price: 200 | Level: 1 | Effect: +75 Strength
9. Frost Blizzard (Ice) | Price: 750 | Level: 5 | Damage: 850 | Mana: 350 | Uses: 3
10. Ice Blade (Ice) | Price: 250 | Level: 1 | Damage: 450 | Mana: 100 | Uses: 3
11. Snow Cannon (Ice) | Price: 500 | Level: 2 | Damage: 650 | Mana: 250 | Uses: 3
12. Cancel

Segojan Earthcaller has 2500 gold.
Enter choice (1-12): 1
Segojan Earthcaller purchased Dagger!

1. Buy Items
2. Sell Items
3. Repair Items
4. Exit Market
Enter choice (1-4): 1

Select a hero:
1. Gaerdal Ironhand [Gold: 854]
2. Segojan Earthcaller [Gold: 2300]
3. Skoraeus Stonebones [Gold: 2500]
4. Cancel
Enter choice (1-4): 3

===== MARKET INVENTORY =====
1. Scythe | Price: 1000 | Level: 6 | Damage: 1100 | Hands: 2 | Uses: 5
2. Guardian Angel | Price: 1000 | Level: 10 | Defense: 1000 | Uses: 5
3. Full Body Armor | Price: 1000 | Level: 8 | Defense: 1100 | Uses: 5
4. Healing Potion | Price: 250 | Level: 1 | Effect: +100 Health
5. Ambrosia | Price: 1000 | Level: 8 | Effect: +150 All Health/Mana/Strength/Dexterity/Defense/Agility
6. Magic Potion | Price: 350 | Level: 2 | Effect: +100 Mana
7. Strength Potion | Price: 200 | Level: 1 | Effect: +75 Strength
8. Frost Blizzard (Ice) | Price: 750 | Level: 5 | Damage: 850 | Mana: 350 | Uses: 3
9. Ice Blade (Ice) | Price: 250 | Level: 1 | Damage: 450 | Mana: 100 | Uses: 3
10. Snow Cannon (Ice) | Price: 500 | Level: 2 | Damage: 650 | Mana: 250 | Uses: 3
11. Cancel

Skoraeus Stonebones has 2500 gold.
Enter choice (1-11): 4
Skoraeus Stonebones purchased Healing Potion!

1. Buy Items
2. Sell Items
3. Repair Items
4. Exit Market
Enter choice (1-4): 4
Thank you for visiting!
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | H | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | _ | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
d
Party moved successfully.
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | M | H | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | _ | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7   

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common
You've arrived at a market! Press M to enter.

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
s
Party moved successfully.
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | M | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | H | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common

!!! MONSTERS APPEAR !!!

========== BATTLE BEGINS ==========

--- Heroes ---
Gaerdal Ironhand [HP:100 MP:100]
Segojan Earthcaller [HP:100 MP:900]
Skoraeus Stonebones [HP:100 MP:250]

--- Monsters ---
Natsunomeryu [HP:100 DMG:100 DEF:200 DODGE:10.0%]
Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]

===== ROUND 1 =====

--- HEROES' TURN ---

Gaerdal Ironhand's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1

Select target:
1. Natsunomeryu [HP:100 DMG:100 DEF:200 DODGE:10.0%]
2. Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
3. Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]
Enter choice (1-3): 1
Natsunomeryu has been defeated!
Gaerdal Ironhand attacked Natsunomeryu for 700 damage!

Segojan Earthcaller's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1

Select target:
1. Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
2. Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]
Enter choice (1-2): 1
Desghidorrah dodged the attack!

Skoraeus Stonebones's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 3

Available Potions:
1. Healing Potion | Price: 250 | Level: 1 | Effect: +100 Health
2. Cancel (attack instead)
Enter choice (1-2): 1
Skoraeus Stonebones recovered 100 HP!

--- MONSTERS' TURN ---
Segojan Earthcaller dodged Desghidorrah's attack!
Skoraeus Stonebones dodged Andrealphus's attack!

Heroes regenerate 10% HP and Mana!

===== ROUND 2 =====

--- HEROES' TURN ---

Gaerdal Ironhand's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1

Select target:
1. Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
2. Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]
Enter choice (1-2): 1
Desghidorrah dodged the attack!

Segojan Earthcaller's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1

Select target:
1. Desghidorrah [HP:300 DMG:300 DEF:400 DODGE:35.0%]
2. Andrealphus [HP:200 DMG:600 DEF:500 DODGE:40.0%]
Enter choice (1-2): 1
Desghidorrah has been defeated!
Segojan Earthcaller attacked Desghidorrah for 800 damage!

Skoraeus Stonebones's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1
Andrealphus dodged the attack!

--- MONSTERS' TURN ---
Skoraeus Stonebones dodged Andrealphus's attack!

Heroes regenerate 10% HP and Mana!

===== ROUND 3 =====

--- HEROES' TURN ---

Gaerdal Ironhand's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1
Andrealphus dodged the attack!

Segojan Earthcaller's turn:
1. Attack with weapon
2. Cast a spell
3. Use a potion
4. Change equipment
5. Display info
Enter choice (1-5): 1
Andrealphus has been defeated!
Segojan Earthcaller attacked Andrealphus for 800 damage!

========== BATTLE ENDED ==========
*** VICTORY! ***

=== REWARDS ===
Experience: 6 per hero (only alive heroes)
Gold: 600 per hero (only alive heroes)
Gaerdal Ironhand gained 6 experience!
*** Gaerdal Ironhand leveled up to level 2! ***
Stats increased!
Gaerdal Ironhand received rewards!
Segojan Earthcaller gained 6 experience!
*** Segojan Earthcaller leveled up to level 2! ***
Stats increased!
Segojan Earthcaller received rewards!
Skoraeus Stonebones gained 6 experience!
*** Skoraeus Stonebones leveled up to level 2! ***
Stats increased!
Skoraeus Stonebones received rewards!
========== WORLD MAP ==========
  +---+---+---+---+---+---+---+---+
0 | _ | M | M | X | _ | _ | M | M |
  +---+---+---+---+---+---+---+---+
1 | _ | X | H | _ | X | _ | _ | _ |
  +---+---+---+---+---+---+---+---+
2 | _ | X | _ | _ | X | M | M | X |
  +---+---+---+---+---+---+---+---+
3 | M | M | _ | X | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
4 | M | _ | _ | _ | _ | X | _ | M |
  +---+---+---+---+---+---+---+---+
5 | _ | X | _ | _ | M | X | M | M |
  +---+---+---+---+---+---+---+---+
6 | _ | M | _ | M | _ | _ | M | _ |
  +---+---+---+---+---+---+---+---+
7 | _ | _ | _ | M | X | M | _ | M |
  +---+---+---+---+---+---+---+---+
    0   1   2   3   4   5   6   7

Legend: H = Heroes | M = Market | X = Inaccessible | _ = Common

What would you like to do? Enter w/a/s/d/i/p/q/m (if on market tile):
