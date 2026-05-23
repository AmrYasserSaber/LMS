package com.library.models;

public class PremiumUser extends User {
    public PremiumUser(String name) {
        super(name);
    }

    @Override
    public boolean isPremium() {
        return true;
    }
}
