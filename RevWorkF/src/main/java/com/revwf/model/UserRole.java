package com.revwf.model;
public enum UserRole {
    ADMIN(1),
    MANAGER(2),
    EMPLOYEE(3);

    private final int id;

    UserRole(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static UserRole fromId(int id) {
        for (UserRole role : values()) {
            if (role.id == id) return role;
        }
        return EMPLOYEE;
    }
}
