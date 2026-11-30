package ui;

import domain.User;

import java.util.ArrayList;
import java.util.Random;

public class Login {
    public void start(){

        ArrayList<User> users = new ArrayList<>();

        while(true) {
            System.out.println("====================================");
            System.out.println("==❤️❤️== Welcome to the TFG  =⚔️⚔️=");
            System.out.println("====================================");
            System.out.println("Select: 1. Login 2. Register 3. Exit");

            String input = IO.readln();
            switch (input){
                case "1" -> login(users);
                case "2" -> register(users);
                case "3" -> exit();
                default -> IO.println("Invalid Input! Please try again!");
            }
        }
    }

    public void login(ArrayList<User> users){
        String username = IO.readln("Please Enter Username: ");
        if (!contains(username, users)){
            IO.println("Username: " + username + " does not exist!");
            return;
        }

        int index = getIndex(users, username);
        User u =  users.get(index);
        if (!u.isStatus()){
            IO.println("The user " + username + " is banned currently!");
            return;
        }

        String rightPassword = u.getPassword();

        for (int i = 0; i < 3; i++) {
            String password = IO.readln("Please Enter Password: ");

            while (true) {
                String vcode = getVCode();
                System.out.println("Verification code: " + vcode);
                String code = IO.readln("Please Enter Code: ");

                if (code.equals(vcode)) {
                    System.out.println("Verification code successful!");
                    break;
                } else {
                    System.out.println("Verification code failed! Please try again!");
                }
            }

            if (password.equals(rightPassword)) {
                System.out.println("Login successful! Game Starts!");
                FightingGame fg = new FightingGame();
                fg.gameStart(u.getUsername());
                break;
            }else{
                System.out.println("Wrong password! Please try again!");
                if (i == 2){
                    u.setStatus(false);
                    System.out.println("Username: " + username + " is banned currently!");
                    return;
                }else{
                    System.out.println("Wrong password!" + (2 - i) + " times left");
                }
            }
        }
    }

    public void register(ArrayList<User> users) {
        String username;
        String password;
        while (true) {
            username = IO.readln("Please enter your username: ");
            if (!checkLen(3, 16, username)) {
                IO.println("Username must be between 3 and 16 characters long.");
                continue;
            }

            if (!checkUsername(username)) {
                IO.println("Username must contain only letters and numbers, and must include at least one letter.");
                continue;
            }

            if (contains(username, users)) {
                IO.println("Username already exists. Please try again.");
                continue;
            }

            break;
        }

        while (true) {
            password = IO.readln("Please enter your password: ");
            String password2 = IO.readln("Please enter your password again: ");
            if (!checkLen(3, 8, password)) {
                IO.println("Password must be between 8 and 16 characters long.");
                continue;
            }

            if (!checkPassword(password)) {
                IO.println("Password must contains only letters and numbers.");
                continue;
            }

            if (!password.equals(password2)) {
                IO.println("Passwords do not match. Please try again.");
                continue;
            }
            break;
        }
        User user = new User(username, password);
        users.add(user);
        IO.println("Register Successful!");
    }

    public void exit(){
        IO.println("Exit the Game...");
        System.exit(0);
    }

    public boolean checkLen(int minLen, int maxLen, String str){
        return str.length() >= minLen && str.length() <= maxLen;
    }

    public int[] getCount(String userinfo){
        int charCount = 0;
        int numCount = 0;
        int otherCount = 0;
        for (int i = 0; i < userinfo.length(); i++) {
            char c =  userinfo.charAt(i);
            if (c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z') {
                charCount++;
            }else if (c >= '0' && c <= '9') {numCount++;}
            else{otherCount++;}
        }
        return new int[]{charCount, numCount, otherCount};
    }

    public boolean checkUsername(String username){
        int[] arr = getCount(username);
        return arr[0] > 0 && arr[1] >= 0 && arr[2] == 0;
    }

    public boolean checkPassword(String password){
        int[] arr = getCount(password);
        return arr[0] > 0 && arr[1] > 0 && arr[2] == 0;
    }

    public boolean contains(String username, ArrayList<User> users){
        for (User u : users){
            if (u.getUsername().equals(username)){
                return true;
            }
        }
        return false;
    }

    public String getVCode(){
        StringBuilder sb = new StringBuilder();
        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            if (rand.nextBoolean()){
                sb.append((char)('a' +rand.nextInt(26)));
            }else{
                sb.append((char)('A' +rand.nextInt(26)));
            }
        }

        sb.setCharAt(rand.nextInt(5), (char)('0' +rand.nextInt(10)));
        return sb.toString();
    }

    public int getIndex(ArrayList<User> users, String username){
        for (int i = 0; i < users.size(); i++){
            if (users.get(i).getUsername().equals(username)){
                return i;
            }
        }
        return -1;
    }
}
