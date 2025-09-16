package com.quizapp.model;

public class User {
    private int id;
    private String username;
    private String password; // hashed

    public User() {}

    public User(int id, String username, String password) {
        this.id = id; this.username = username; this.password = password;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public void setId(int id) { this.id = id; }
}
