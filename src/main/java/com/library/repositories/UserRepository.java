package com.library.repositories;

import com.library.models.User;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class UserRepository {
    private final Map<String, User> usersById = new LinkedHashMap<>();

    public User save(User user) {
        usersById.put(user.getId(), user);
        return user;
    }

    public Optional<User> findById(String id) {
        return Optional.ofNullable(usersById.get(id));
    }

    public List<User> findAll() {
        return new ArrayList<>(usersById.values());
    }
}

