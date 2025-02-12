package com.core.Q36.transientdemo;

import java.io.Serializable;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    transient private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
