# Text-Based Fighting Game

## Functionality 1: Registration, Login, and Password Reset

Description: Players can register an account, log in, and reset a forgotten password
by matching their registered phone number. After a successful login, the game starts
using the player's username.

### 1. User:

attribute: id, username, password, status, phone

**Description**

#### 1. id:

* user could not set, it's generated automatically.
* format: user + ***** (* represents digit)

#### 2. username:

* The username is unique
* Its length should be between 3 and 16
* It must contain only letters and numbers, and must include at least one letter.

#### 3. password:

* length: 8 ~ 16
* It must contain only letters and numbers, with at least one letter and one number.

#### 4. status:

* It should be active by default
* Three incorrect passwords in one login attempt or three incorrect phone-number entries in one password-reset attempt change the account status to banned.
* Banned accounts cannot log in or reset their password. Players must contact customer support to request help; an in-game support or unban flow is not implemented.

#### 5. phone:

* A phone number is required during registration.
* It must contain exactly 11 ASCII digits (0–9).
* Store it as a string so that leading zeros are preserved.
* Phone numbers are not required to be unique across accounts.
* Password reset compares the entered number with the stored number; no SMS code is sent.


### 2. Home Page

```java
System.out.println("====================================");
System.out.println("==❤️❤️== Welcome to the TFG  =⚔️⚔️===");
System.out.println("====================================");
System.out.println("Select: 1. Login 2. Register 3. Exit 4. Forget PW?");
```

#### 2.1 Register

* Enter a unique username, an 11-digit phone number, and a password in that order.
* All values must meet the attribute requirements above.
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

#### 2.3 Password Reset

1. Select option 4 from the home menu.
2. Enter the username. Reject unknown usernames and banned accounts, then return to the home menu.
3. Enter the phone number registered to that account.
4. If it matches, enter and confirm a new password using the same rules as registration.
5. Update the existing account's password, display a success message, and return to the home menu. Do not start the game automatically.

* Allow up to three phone-number entries in one reset attempt. Show the remaining attempts after each of the first two incorrect entries.
* After three incorrect entries, ban the account and return to the home menu. Keep the original password unchanged.
* Invalid new passwords or mismatched confirmation can be retried without repeating phone verification.
* A successful reset replaces the old password and leaves the account active.
* The new password may be the same as the old password; the current implementation does not prohibit reuse.
* Password changes remain in memory for the current program session only.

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
* Consumable item drops and inventory management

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
* The hero starts with full HP, full MP, all three player skills, and an empty inventory.
* Non-integer and out-of-range integer input (outside Java int limits) displays an error and prompts for another number before allocating points.

#### 2.2 Character Attributes

| Attribute | Description | Base Value | Growth |
|---|---|---|---|
| Character Name | Taken from the player's login information | N/A | N/A |
| Health Points (HP) | Determines the character's ability to survive | 100 + allocated points × 10 | +30 every 3 wins |
| Magic Points (MP) | Required to use special skills | 100 maximum MP; starts full | No automatic growth |
| Attack (ATK) | Determines damage output | 10 + allocated points × 2 | +5 every 3 wins |
| Defense (DEF) | Reduces damage taken | 0 + allocated points × 1 | +3 every 3 wins |
| Skill List (Collection) | See Section 2.3 for the player's skill list | N/A | N/A |

#### 2.3 Player Skills

| Skill Name | Cost | Effect | Description |
|---|---|---|---|
| Basic Attack | None | Deals base damage | Standard attack |
| Power Strike | 10 HP + 10 MP | Uses 180% of ATK before enemy defense | Deals high damage at the cost of HP |
| Life Drain | 10 HP + 10 MP | Restores 0–20 HP | A healing skill with a risk–reward trade-off |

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
* Display the hero's current MP, maximum MP, and a separate 20-character MP bar each round.

#### 3.2 Turn Order

1. The player selects a skill or Use Item.
2. Resolve the selected action and check whether the enemy is defeated.
3. If the enemy is alive, it takes its turn.
4. Check whether the player is defeated.
5. If both characters are alive, start the next round.

#### 3.3 Player Actions

* Select 1 for Basic Attack, 2 for Power Strike, 3 for Life Drain, or 4 for Use Item.
* Invalid action selections use Basic Attack by default.
* Use Item opens the hero's inventory; see Section 5 for selection and turn-consumption rules.
* Power Strike and Life Drain require more than 10 current HP and at least 10 current MP.
* Deduct the 10 HP cost before applying the skill's effect and deduct 10 MP after applying the effect.
* Successful special-skill messages display both HP and MP costs. Basic Attack has no resource cost.
* If HP or MP is insufficient, the skill fails without deducting either resource or applying its effect, but the player's turn still ends. The enemy acts if it is alive.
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

#### 3.6 MP System

* Both hero constructors set maximum MP to 100 and current MP to maximum MP.
* Successful Power Strike and Life Drain each consume 10 MP. Exactly 10 MP is sufficient; 0–9 MP is insufficient.
* MP carries over between rounds and battles within a game. There is no automatic per-turn recovery.
* After each victory, restore 30% of maximum MP (currently 30 MP), capped at maximum MP.
* restoreMP accepts a percentage, clamps it to 0–100, and rounds the restored amount down to an integer.
* MP is not allocated through character creation points and does not increase with the every-three-wins attribute reward.
* Enemies do not use MP in the current implementation.

#### 3.7 Console Input

* Registration, login, password reset, hero creation, player turns, inventory selection, and the continue prompt share one Scanner through ConsoleInput.
* Read complete lines to avoid conflicts between token-based and line-based input.
* Trim numeric input before parsing it as a Java int.
* Reject non-integer input, blank numeric input, and numbers outside the Java int range, then prompt again.
* Apply attribute-allocation and inventory-index rules only after a valid integer has been read.
* Do not close the shared input reader during the program session.

### 4. Wins and Progression

#### 4.1 Victory Rewards

* Each defeated enemy restores 30% of maximum MP and adds 1 to the total win count.
* After each victory, restore a random integer from 20 to 40 HP, inclusive, without exceeding maximum HP.
* After victory healing, independently roll a 30% chance to receive one consumable; see Section 5.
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

### 5. Item System

#### 5.1 Consumable Items

| Item Name | Effect |
|---|---|
| Peach | Restores 10 HP |
| Fried Egg | Restores 20 HP |
| Wine-Braised Chicken | Restores 30 HP |
| Black-Backed Bass | Restores 40 HP |
| Jade Soup | Restores 50 HP |

#### 5.2 Item Drops and Inventory

* Each victory has a 30% chance to award one item. Defeats do not award items.
* If a drop occurs, select one of the five item types with equal probability.
* Add the item to the hero's inventory automatically and display its name.
* Display no item-drop message if the roll awards no item.
* Multiple copies of the same item are allowed. Each copy occupies a separate numbered entry.
* The inventory has no configured capacity limit and carries over between battles in the same game.
* Inventory contents are not saved when the program exits.

#### 5.3 Using Items

1. Select option 4, Use Item, during the player's turn.
2. If the inventory is empty, display an empty-inventory message and end the player's turn.
3. Otherwise, display each item's number, name, and healing amount.
4. Enter an item number from 1 to the inventory size. Invalid numbers and non-integer input prompt for another selection.
5. Restore HP up to maximum HP, display the used item's name, and remove exactly the selected inventory entry.
6. End the player's turn. The enemy acts if it is alive.

* Item use has no HP or MP cost.
* Using an item at full HP still removes the item and consumes the player's turn.
* Opening an empty inventory also consumes the player's turn in the current design.
* There is no Back or Cancel option in the current item menu; 0 is invalid.

Example inventory display:

```text
1. Peach(+10HP)
2. Fried Egg(+20HP)
Select the item you want to use:
```

#### 5.4 Data Design

* Consumable stores a String name and an int healAmount.
* Consumable.use(Character) applies healing through Character.heal.
* HeroCharacter stores its items in ArrayList<Consumable> inventory.
* Inventory display numbers start at 1; collection indexes start at 0.

### 6. Current Progress

The following status is based on source-code inspection and focused regression checks.
Compilation, account flows, MP boundaries, item selection, enemy damage, and multi-battle
input checks have passed. Not every acceptance scenario has been verified.

| Feature | Current Status |
|---|---|
| Registration, password validation, verification codes, and account banning | Implemented in the login flow |
| Starting combat after a successful login | App starts the login menu; Login launches combat using the logged-in username |
| Phone-number registration | Implemented: exactly 11 digits; stored on the user account |
| Password reset | Implemented: match the registered phone number, validate and confirm the new password, then update the existing account |
| Password-reset account checks and retry limit | Implemented: reject unknown/banned accounts; ban after three incorrect phone-number entries |
| Shared account/password validation | Login and reset share userExistsAndValid; registration and reset share getPassword |
| Hero creation, attribute allocation, and skill display | Implemented |
| Random enemy selection, turn order, and health bars | Implemented |
| Basic Attack, Power Strike, and Life Drain | Implemented; special skills consume both HP and MP |
| MP initialization, display, skill checks, and victory recovery | Implemented; focused resource-boundary checks passed |
| Enemy Fireball and Defensive Stance | Implemented |
| Enemy Heavy Strike | Implemented; action name matches enemy setup and focused damage checks passed |
| Enemy Quick Attack | Implemented; the combined damage from both hits is deducted from player HP |
| Victory healing, win tracking, hero growth, and enemy growth | Implemented |
| Continue prompt and end-of-game summary | Implemented; two-battle continue/exit regression check passed |
| Consumable drops, inventory display, healing, and removal | Implemented; drops use a 30% roll and item-selection checks passed |
| Shared console reader and integer validation | Implemented through ConsoleInput; mixed invalid-input and consecutive-turn checks passed |
| Saving accounts or game progress | Not implemented; current scope is one program session |

#### 6.1 Remaining Work

* Complete the remaining unchecked acceptance scenarios below, including repeated growth rewards and inventory drops in normal gameplay.
* Add a README with build and run instructions.
* Account lockout intentionally requires customer support. An in-game support or unban flow is outside the current implementation.

#### 6.2 Acceptance Checklist

- [ ] Register a valid account and reject duplicate or invalid usernames.
- [ ] Reject invalid passwords and mismatched password confirmation.
- [ ] Retry incorrect verification codes and ban the account after three incorrect passwords.
- [x] Start the game with the logged-in username (fixed verification code supplied by a temporary test subclass).
- [ ] Verify registration rejects phone numbers with incorrect length or non-digit characters.
- [ ] Verify a successful password reset allows login with the new password and rejects the old password.
- [ ] Verify reset retries incorrect phone numbers and bans the account after three failures.
- [ ] Verify unknown usernames and banned accounts cannot reset passwords.
- [ ] Verify invalid new passwords and mismatched confirmation can be retried.
- [x] Verify non-integer and overflowing attribute input retries before accepting valid allocations.
- [ ] Verify negative and over-budget attribute allocations.
- [ ] Verify each player skill, HP/MP costs, insufficient resources, and invalid skill selection.
- [x] Verify both special skills reject 0, 5, and 9 MP; accept 10 MP; and preserve resources when HP is insufficient.
- [x] Verify Basic Attack works at 0 MP without consuming HP or MP.
- [x] Verify MP initialization, percentage recovery, recovery cap, and the half-full MP bar.
- [ ] Verify victory triggers MP recovery in the complete game flow and carries MP into the next battle.
- [x] Verify Heavy Strike and Quick Attack deduct the expected damage after defense.
- [ ] Verify Fireball and Defensive Stance consumption with focused checks.
- [ ] Verify minimum damage, HP limits, and that defeated enemies cannot take a turn.
- [ ] Verify victory healing, growth after wins 3 and 6, and cumulative enemy growth.
- [x] Verify continuing to a second battle and exiting with the final win summary.
- [ ] Verify the defeat path and final win summary.
- [x] Verify item selection retries mixed non-integer and out-of-range input, heals, and removes one entry.
- [x] Verify registration, password reset, hero creation, item use, repeated turns, and continue responses can share one input stream.
- [ ] Verify duplicate items, empty inventory, full-HP use, and drops in normal gameplay.

#### 6.3 Verification Record

* Compiled all current Java sources with the installed JDK 26 into a temporary directory.
* Ran the real App flow with the updated 8–16 character password rule: register an account with a phone number, reset its password with a matching number, verify the success message, return to the menu, and exit.
* Ran focused reset checks with a temporary account and verified the stored password and account status:
  * One incorrect phone number followed by the correct number; reject a letters-only password, a too-short password, a too-long password, and mismatched confirmation before accepting a valid password.
  * Three incorrect phone numbers; preserve the password and ban the account.
  * An already banned account; reject reset and preserve its state.
  * An unknown username; leave the existing account unchanged.
* These password-reset checks do not verify subsequent login with the changed password; that remains on the acceptance checklist.

* Latest MP verification: all Java sources compiled, and 13 focused skill/resource cases passed using temporary test files. Both special skills were checked at 0, 5, 9, 10, and 100 MP, plus insufficient-HP checks and Basic Attack at 0 MP.
* Additional MP checks passed for both constructors, 30% recovery, recovery capping, percentages below 0 and above 100, recovery with a different maximum MP, and a half-full 20-character MP bar. Full-game victory recovery remains untested.

* Input and combat regression checks after the fixes:
  * Compiled all sources, including the new ConsoleInput utility.
  * Used one input stream for registration, password reset, hero creation, item use, consecutive combat turns, and subsequent continue responses.
  * Rejected alphabetic and overflowing attribute input, plus mixed invalid inventory input, before accepting valid choices.
  * Verified Heavy Strike and Quick Attack deduct the expected damage and the enemy-turn heading displays the enemy's actual name.
  * Ran two battles with a temporary test hero, including item use, victory, continuing, and exiting with two total wins.
  * Ran registration through successful login, normal hero creation, battle victory, and program exit using a fixed verification code from a temporary Login subclass.
* Temporary regression helpers were run outside the repository. The checks are focused evidence, not an exhaustive playthrough or a committed automated test suite.
