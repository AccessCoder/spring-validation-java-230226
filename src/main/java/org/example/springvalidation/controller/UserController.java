package org.example.springvalidation.controller;

import org.example.springvalidation.model.UserData;
import org.example.springvalidation.model.UserEntity;
import org.example.springvalidation.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserEntity> findAll() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserEntity findUserById(@PathVariable String id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public UserEntity saveUser(@RequestBody UserData user) {
        return userService.saveNewUser(user);
    }

    @GetMapping("/fetch")
    public UserEntity findUserByMobileNumber(@RequestParam String mobile) {
        return userService.getUserByMobileNumber(mobile);
    }
}
