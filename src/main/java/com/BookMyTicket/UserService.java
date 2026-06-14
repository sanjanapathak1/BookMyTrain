package com.BookMyTicket;

import java.util.HashMap;
import java.util.Map;

public class UserService {
    Map<String, User> users = new HashMap<String, User>();
    private static User CurrentUser = null;

    public static User getCurrentUser() {
        return CurrentUser;
    }

    public boolean RegisterUser(String Fullname, String username, String password, int contact) {
        if (users.containsKey(username)) {
            System.out.println("Username Already Exists");
            return false;
        }
        User user = new User(username, password, Fullname, contact);
        users.put(username, user);
        System.out.println("User Registered");
        return true;
    }

    public boolean LoginUser(String username, String password) {
        if (!users.containsKey(username)) {
            System.out.println("User Doesn't Exists");
            return false;
        }
        User user = users.get(username);
        if (user.getPassword().equals(password)) {
            CurrentUser = user;
            System.out.println("Welcome " + user.getUsername() + "!  How may we help you?");
            return true;
        }
        System.out.println("Invalid Password");
        return false;
    }

    public void logout() {
        if (CurrentUser != null) {
            System.out.println(CurrentUser.getUsername() + " is logged out");
            CurrentUser = null;
        }
    }

    public static boolean isLoggedIn() {
        return CurrentUser != null;
    }
}