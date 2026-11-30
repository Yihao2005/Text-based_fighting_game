package domain;

import java.util.Random;

public class User {
    private String id;
    private String username;
    private String password;
    private boolean status; // true: active false: banned
    private String phone;


    public User(String username, String password) {
        this.id = createID();
        this.username = username;
        this.password = password;
        this.status = true;
    }

    public String createID(){
        StringBuilder builder = new StringBuilder("user");

        Random random = new Random();
        for (int i = 0; i < 5; i++){
            builder.append(random.nextInt(10));
        }
        return builder.toString();
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getPhone() {
        return phone;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
