# Text-based fighting Game
## Functionality 1: Register and Login 
Description: The game is able to register and login. When you login
in Successfully, the game would start.

### 1. User:
attribute: id, username, password, status

**Description**
#### 1. id:
* user could not set, it's generated automatically.
* format: user + ***** (* represents digit)

#### 2. username:
* The username is unique
* Its length should be between 3 and 16
* It must contain only letters and numbers, and must include at least one letter.

#### 3. password:
* length: 3 ~ 8
* only the combination of number and characters

#### 4. status:
* It should be active by default
* If the password entered is wrong three times continuously, the status would convert to banned.


### 2. Home Page
```java
System.out.println("====================================");
System.out.println("==❤️❤️== Welcome to the TFG  =⚔️⚔️===");
System.out.println("====================================");
System.out.println("Select: 1. Login 2. Register 3. Exit");
```

#### 2.1 Register
* You need to meet user's every attributes' requirement
* Users must enter their password twice. The passwords must match to complete registration.

#### 2.2 LogIn:
* Enter username
* Enter password
* Enter verification code
* If there are three invalid logIn, the account would be banned. 

## Functionality 2: Text-based fighting game
### 1. Game overview
#### 1.1 Game Name
Text-based fighting game (TFG)

#### 1.2 Game Type
Turn based Text RPG

#### 1.3 Game gole
Players could create character, assign points onto attribution and use a series of
skills to beat enemy. When the players have fixed wins, they could develop character's 
attributions.

#### 1.4 Core mechanism
* Creating character and assign attribution points
* Turn-based fighting system
* Skill system
* wins accumulation and develop system

### 2. Character system
#### 2.1 Creating character
* Character name is from login
* The character's attribute coming from Starting Stats, we assign 20 points onto three attributions:
* * Heart (each point + 10 HP)
* * Attack (each point + 2 ATK)
* * Defence (each point + 1 DEF)

#### 2.2 Character attribution
| Attribute | Description | Base Value | Growth |
|---|---|---|---|
| Character Name | Taken from the player's login information | N/A | N/A |
| Health Points (HP) | Determines the character's ability to survive | 100 + allocated points × 10 | +30 every 3 wins |
| Attack (ATK) | Determines damage output | 10 + allocated points × 2 | +5 every 3 wins |
| Defense (DEF) | Reduces damage taken | 0 + allocated points × 1 | +3 every 3 wins |
| Skill List (Collection) | See Section 2.3 for the player's skill list | N/A | N/A |

#### 2.3 Player's Skill
| Skill Name | Cost | Effect | Description |
|---|---|---|---|
| Basic Attack | None | Deals base damage | Standard attack |
| Power Strike | 10 HP | Deals damage equal to 180% of ATK | Deals high damage at the cost of HP |
| Life Drain | 10 HP | Restores 0–20 HP | A healing skill with a risk–reward trade-off |

#### 2.4 Enemy Types
| Enemy Name | HP | ATK | DEF | Skill |
|---|---|---|---|---|
| Novice Warrior | 80 | 15 | 10 | Heavy Strike (150% damage) |
| Agile Assassin | 60 | 20 | 5 | Quick Attack (two hits, each dealing 50% damage) |
| Armored Tank | 120 | 10 | 20 | Defensive Stance (reduces damage taken by 50% next turn) |
| Mysterious Mage | 70 | 25 | 8 | Fireball (180% damage) |