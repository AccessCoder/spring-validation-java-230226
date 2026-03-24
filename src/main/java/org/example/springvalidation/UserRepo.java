package org.example.springvalidation;

import org.example.springvalidation.model.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepo {

    private final HashMap<String, UserEntity> users = new HashMap<>();

    public List<UserEntity> findAll() {
        return new ArrayList<>(users.values());
    }

    public Optional<UserEntity> findById(String id) {
        return Optional.ofNullable(users.get(id));
    }

    public UserEntity save(UserEntity user) {
        users.put(user.getId(), user);
        return users.get(user.getId());
    }

    public Optional<UserEntity> findByMobileNumber(String mobileNumber) {
        for (UserEntity user : users.values()) {
            if (user.getMobileNumber().equals(mobileNumber)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
}
