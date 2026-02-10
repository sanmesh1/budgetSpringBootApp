package com.sanmesh.budgetingApp;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserTable {

    @Id
    private String username;

    public UserTable() {}

    public UserTable(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

}
