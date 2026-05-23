package com.library.models;

import java.util.Objects;
import java.util.UUID;

public class User {
    private final String id;
    private String name;

    public User(String name) {
        this(UUID.randomUUID().toString(), name);
    }

    protected User(String id, String name) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public boolean isPremium() {
        return false;
    }

    @Override
    public String toString() {
        return name + (isPremium() ? " (Premium)" : "");
    }
}
