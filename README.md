# Text-Based Fighting Game

A Java console RPG where you create a hero, fight random enemies, manage HP and MP, and collect healing items. Win battles to strengthen your hero and see how long you can survive as enemies grow stronger.

This is a learning project for practicing Java classes, inheritance, collections, input validation, and turn-based game logic.

## Features

- Account registration, login, verification codes, and phone-based password reset.
- Hero creation with 20 attribute points to allocate.
- Turn-based combat against four enemy types with different special skills.
- HP and MP bars, skill costs, and victory recovery.
- Character growth every three wins and increasing enemy difficulty.
- Consumable item drops and a numbered inventory.
- Shared console input with validation for numeric selections.

## Getting Started

### Requirements

- JDK 17 or later, with both `java` and `javac` available.
- A terminal that supports UTF-8 for health bars and emoji.
- Git if you want to clone the repository.

No external libraries, Maven, or Gradle are required.

### Clone

```bash
git clone https://github.com/Yihao2005/Text-based_fighting_game.git
cd Text-based_fighting_game
```

If you downloaded a ZIP instead, extract it and open a terminal in the project folder.

### Build and Run

On macOS or Linux, run these commands from the project root:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/App.java src/domain/*.java src/item/*.java src/ui/*.java src/util/*.java
java -cp out App
```

In Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $sources
java -cp out App
```

To use IntelliJ IDEA, open the project, select a JDK, mark `src` as the Sources Root if necessary, and run `App.main()` in `src/App.java`.

## How to Play

### 1. Register and Log In

Choose **2** to register, then **1** to log in.

| Field | Rules |
|---|---|
| Username | 3–16 characters; ASCII letters and digits only; at least one letter; unique and case-sensitive |
| Phone number | Exactly 11 digits |
| Password | 8–16 characters; ASCII letters and digits only; at least one letter and one digit; entered twice for confirmation |

Login requires the displayed five-character verification code. Codes are case-sensitive and change after an incorrect entry. Three incorrect passwords in one login attempt ban the account for the current session.

Choose **4** from the home menu to reset a password by matching the registered phone number. Three incorrect phone-number entries during one reset attempt also ban the account. Banned accounts cannot log in or reset passwords; the design calls for contacting customer support, but a support or unban feature is not implemented.

### 2. Create Your Hero

Your hero uses your username. Allocate up to 20 points in this order:

| Attribute | Starting Value | Bonus per Point |
|---|---|---|
| HP | 100 | +10 maximum HP |
| ATK | 10 | +2 ATK |
| DEF | 0 | +1 DEF |
| MP | 100 | Not allocated through points |

Negative allocations become 0, and allocations above the remaining budget use all remaining points. Unused points are discarded. Your hero starts with full HP and MP.

### 3. Choose an Action

You act first each round. If the enemy survives, it takes a turn.

| Option | Action | Cost | Effect |
|---|---|---|---|
| 1 | Basic Attack | None | Deals damage based on ATK and enemy DEF |
| 2 | Power Strike | 10 HP + 10 MP | Uses 180% of ATK before subtracting enemy DEF |
| 3 | Life Drain | 10 HP + 10 MP | Restores a random 0–20 HP after paying the HP cost |
| 4 | Use Item | One inventory item | Restores HP according to the selected item |

- Special skills require **more than 10 HP** and **at least 10 MP**.
- A failed skill due to insufficient resources still ends your turn, without consuming HP or MP.
- Life Drain heals only your hero; it does not damage the enemy.
- Each damaging hit deals at least 1 damage after defense.
- An invalid action uses Basic Attack by default.
- Using an item ends your turn. Opening an empty inventory also ends your turn, and using an item at full HP still consumes it.

### 4. Defeat Enemies and Collect Rewards

| Enemy | Initial HP | ATK | DEF | Special Skill |
|---|---|---|---|---|
| Novice Warrior | 80 | 15 | 10 | Heavy Strike: 150% of ATK before defense |
| Agile Assassin | 60 | 20 | 5 | Quick Attack: two hits, each using half ATK before defense |
| Armored Tank | 120 | 10 | 20 | Defensive Stance: halves the next incoming hit, minimum 1 damage |
| Mysterious Mage | 70 | 25 | 8 | Fireball: 180% of ATK before defense |

Each enemy has a 50% chance to use its special skill instead of Basic Attack each turn.

After a victory:

- Gain 1 win.
- Recover 30% of maximum MP and a random 20–40 HP, capped at the respective maximums.
- Have a 30% chance to receive one random healing item. All five item types are equally likely when a drop occurs.
- Every 3 wins, gain +30 maximum HP, +5 ATK, and +3 DEF. The maximum-HP increase does not immediately heal you.

Before every battle after the first, all enemy types gain +10 maximum HP, +3 ATK, and +2 DEF, and reset to full HP.

Enter **y** or **Y** after a victory to continue. Any other response ends the game. Reaching 0 HP also ends the game and displays your total wins.

### Healing Items

| Item | HP Restored |
|---|---|
| Peach | 10 |
| Fried Egg | 20 |
| Wine-Braised Chicken | 30 |
| Black-Backed Bass | 40 |
| Jade Soup | 50 |

Items are stored as separate numbered inventory entries, including duplicates. Select an entry to use and remove one item. Healing cannot exceed maximum HP. The item menu currently has no cancel option.

## Project Structure

```text
src/
├── App.java                    # Program entry point
├── domain/
│   ├── Character.java          # Shared character stats, damage, and healing
│   ├── HeroCharacter.java      # Hero skills, MP, and inventory
│   ├── EnemyCharacter.java     # Enemy skill and defensive stance
│   └── User.java               # Account information
├── item/
│   └── Consumable.java         # Healing item data and effect
├── ui/
│   ├── Login.java              # Registration, login, and password reset
│   └── FightingGame.java       # Character creation and combat loop
└── util/
    └── ConsoleInput.java       # Shared input reader and integer validation

docs/
└── requirements.md             # Detailed rules and implementation progress
```

## Current Limitations

- Accounts, passwords, bans, hero stats, wins, and inventory exist only in memory and are lost when the program exits.
- Account handling is a learning exercise: passwords are stored as plain strings in memory, and phone matching does not send an SMS code. Use sample credentials rather than real account details.
- Ending a game exits the application rather than returning to the login menu.
- There is no save/load system, graphical interface, or committed automated test suite yet.

See [the requirements document](docs/requirements.md) for detailed behavior, verification records, and remaining acceptance checks.
