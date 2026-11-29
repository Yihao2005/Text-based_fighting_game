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


## Functionality 2: Home Page
```java
System.out.println("====================================");
System.out.println("==❤️❤️== Welcome to the TFG  =⚔️⚔️===");
System.out.println("====================================");
System.out.println("Select: 1. Login 2. Register 3. Exit");
```

### 2.1 Register
* You need to meet user's every attributes' requirement
* Users must enter their password twice. The passwords must match to complete registration.

### 2.2 LogIn:
* Enter username
* Enter password
* Enter verification code
* If there are three invalid logIn, the account would be banned. 