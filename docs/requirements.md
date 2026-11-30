# Text-Based Fighting Game
## Functionality 1: Register and Login 
Description: Players can register an account and log in. After a successful login,
the game starts using the player's username.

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
* It must contain only letters and numbers, with at least one letter and one number.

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
* After three consecutive incorrect password attempts in one login attempt, the account is banned.
* Banned accounts cannot log in.
* The verification code contains five characters: four letters and one digit.
* Verification codes are case-sensitive. A new code is generated after each incorrect entry.
* Incorrect verification codes can be retried without using a password attempt.
* Accounts and banned status are stored in memory for the current program session only.

## Functionality 2: Text-based fighting game
### 1. Game overview
#### 1.1 Game Name
Text-based fighting game (TFG)

#### 1.2 Game Type
Turn based Text RPG

#### 1.3 Game Goal
Players can create a character, allocate attribute points, and use skills to defeat
enemies. Every three wins, the character gains stronger attributes.

#### 1.4 Core Mechanisms
* Character creation and attribute point allocation
* Turn-based combat
* Player and enemy skills
* Win tracking and character growth
* Increasing enemy difficulty

### 2. Character system
#### 2.1 Creating character
* Character name is from login
* The player receives 20 points to allocate among three attributes:
  * Health: each point adds 10 HP.
  * Attack: each point adds 2 ATK.
  * Defense: each point adds 1 DEF.
* Attributes are entered in the order Health, Attack, and Defense.
* Negative allocations are treated as 0. Allocations above the remaining budget use all remaining points.
* Unused points are not automatically allocated and have no effect.
* The hero starts with full HP and all three player skills.

#### 2.2 Character Attributes
| Attribute | Description | Base Value | Growth |
|---|---|---|---|
| Character Name | Taken from the player's login information | N/A | N/A |
| Health Points (HP) | Determines the character's ability to survive | 100 + allocated points × 10 | +30 every 3 wins |
| Attack (ATK) | Determines damage output | 10 + allocated points × 2 | +5 every 3 wins |
| Defense (DEF) | Reduces damage taken | 0 + allocated points × 1 | +3 every 3 wins |
| Skill List (Collection) | See Section 2.3 for the player's skill list | N/A | N/A |

#### 2.3 Player Skills
| Skill Name | Cost | Effect | Description |
|---|---|---|---|
| Basic Attack | None | Deals base damage | Standard attack |
| Power Strike | 10 HP | Uses 180% of ATK before enemy defense | Deals high damage at the cost of HP |
| Life Drain | 10 HP | Restores 0–20 HP | A healing skill with a risk–reward trade-off |

#### 2.4 Enemy Types
| Enemy Name | HP | ATK | DEF | Skill |
|---|---|---|---|---|
| Novice Warrior | 80 | 15 | 10 | Heavy Strike (150% damage) |
| Agile Assassin | 60 | 20 | 5 | Quick Attack (two hits, each dealing 50% damage) |
| Armored Tank | 120 | 10 | 20 | Defensive Stance (halves the next incoming hit, with a minimum of 1 damage) |
| Mysterious Mage | 70 | 25 | 8 | Fireball (180% damage) |

* Enemy damage percentages are applied to ATK before the target's defense is subtracted.
* Quick Attack applies defense separately to each of its two hits.

### 3. Combat System
#### 3.1 Battle Setup
* Select one of the four enemy types randomly for each battle.
* Start battle and round numbers at 1.
* Display the enemy's name and attributes before combat.
* Display both characters' names, current HP, maximum HP, and a 20-character health bar each round.

#### 3.2 Turn Order
1. The player selects a skill.
2. Apply the player's skill and check whether the enemy is defeated.
3. If the enemy is alive, it takes its turn.
4. Check whether the player is defeated.
5. If both characters are alive, start the next round.

#### 3.3 Player Actions
* Select 1 for Basic Attack, 2 for Power Strike, or 3 for Life Drain.
* Invalid skill selections use Basic Attack by default.
* Power Strike and Life Drain require more than 10 current HP.
* Deduct the 10 HP cost before applying the skill's effect.
* If HP is insufficient, the skill fails without deducting HP, but the player's turn still ends.
* Life Drain restores a random integer from 0 to 20 HP, inclusive, after paying its cost. It does not damage the enemy.

#### 3.4 Damage and Healing
* Basic damage = max(ATK - target DEF, 1).
* Skill damage = max(integer part of (ATK × skill multiplier) - target DEF, 1).
* Quick Attack deals two hits, each using integer division of ATK by 2 before subtracting DEF.
* Defensive Stance halves the next incoming hit using integer division, with a minimum of 1 damage, then ends.
* HP cannot fall below 0 or exceed maximum HP.
* A character is defeated when its HP reaches 0.

#### 3.5 Enemy Actions
* Each enemy has a 50% chance to use Basic Attack and a 50% chance to use its special skill each turn.
* Enemy special skills have no HP cost.
* Defensive Stance remains active until the enemy takes a hit. It does not stack.

### 4. Wins and Progression
#### 4.1 Victory Rewards
* Each defeated enemy adds 1 to the total win count.
* After each victory, restore a random integer from 20 to 40 HP, inclusive, without exceeding maximum HP.
* Every 3 wins, increase the hero's maximum HP by 30, ATK by 5, and DEF by 3.
* Victory healing happens before attribute growth. Increasing maximum HP does not automatically increase current HP.

#### 4.2 Enemy Growth
* Starting with battle 2, increase every enemy type's maximum HP by 10, ATK by 3, and DEF by 2 before each new battle.
* Restore enemies to their updated maximum HP and clear Defensive Stance before selecting the next opponent.
* These increases accumulate across battles within the current game.

#### 4.3 Continuing and Ending the Game
* After each victory, ask whether the player wants to start another battle.
* Entering y or Y starts the next battle. Any other response ends the game.
* The game also ends when the player is defeated.
* Display the total wins and a closing message, then exit the program.
* Hero attributes, wins, and enemy growth are not saved between program runs.

### 5. Current Progress
The following status is based on source-code inspection, not a completed gameplay test.

| Feature | Current Status |
|---|---|
| Registration, password validation, verification codes, and account banning | Implemented in the login flow |
| Starting combat after a successful login | Implemented in Login; App currently starts combat directly as AAA for development |
| Hero creation, attribute allocation, and skill display | Implemented |
| Random enemy selection, turn order, and health bars | Implemented |
| Basic Attack, Power Strike, and Life Drain | Implemented |
| Enemy Fireball and Defensive Stance | Implemented |
| Enemy Heavy Strike | Incomplete: enemy setup uses Heavy Strike, but the action handler checks Power Strike |
| Enemy Quick Attack | Incomplete: damage is calculated and displayed but is not deducted from player HP |
| Victory healing, win tracking, hero growth, and enemy growth | Implemented |
| Continue prompt and end-of-game summary | Implemented |
| Saving accounts or game progress | Not implemented; current scope is one program session |

#### 5.1 Remaining Work
* Restore the login entry point in App when the direct combat development shortcut is no longer needed.
* Match the Novice Warrior's skill name with its action handler.
* Apply Quick Attack damage to the player.
* Handle non-integer attribute input without crashing.
* Use a consistent console input reader to avoid conflicts between Scanner and IO.readln.
* Correct the password-length error message to match the 3–8 character rule.

#### 5.2 Manual Acceptance Checklist
- [ ] Register a valid account and reject duplicate or invalid usernames.
- [ ] Reject invalid passwords and mismatched password confirmation.
- [ ] Retry incorrect verification codes and ban the account after three incorrect passwords.
- [ ] Start the game with the logged-in username.
- [ ] Verify attribute allocation, including zero, negative, over-budget, and non-integer input.
- [ ] Verify each player skill, HP costs, insufficient HP, and invalid skill selection.
- [ ] Verify all enemy skills, including both Quick Attack hits and Defensive Stance consumption.
- [ ] Verify minimum damage, HP limits, and that defeated enemies cannot take a turn.
- [ ] Verify victory healing, growth after wins 3 and 6, and cumulative enemy growth.
- [ ] Verify the continue prompt, defeat, and final win summary.
