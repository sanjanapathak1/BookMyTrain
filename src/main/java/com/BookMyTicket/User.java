package com.BookMyTicket;

public class User {
    public String Username;
    public String Password;
    public String fullName;
    public int contact;

    public User(String username, String password, String fullName, int contact) {
        Username = username;
        Password = password;
        this.fullName = fullName;
        this.contact = contact;
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getContact() {
        return contact;
    }

    public void setContact(int contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return fullName + " ( " + Username + " ) ";
    }
}