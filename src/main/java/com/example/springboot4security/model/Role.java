package com.example.springboot4security.model;

public enum Role {
    ADMIN("Administrator"),
    USER("User");

    private final String displayName;

    Role(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getAuthority() {
        return "ROLE_"+this.name();
    }
}
