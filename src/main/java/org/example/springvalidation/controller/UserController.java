package org.example.springvalidation.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.example.springvalidation.model.UserData;
import org.example.springvalidation.model.UserEntity;
import org.example.springvalidation.service.UserService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@Validated //Prüft alle Validierungsinstanzen die im Controller stattfinden z. B. das @Pattern in der findByMobileNumber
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

    //@Valid "aktiviert" die Prüfung aller Validierungsinstanzen die wir in einem Objekt definiert haben
    @PostMapping
    public UserEntity saveUser(@Valid @RequestBody UserData user) {
        return userService.saveNewUser(user);
    }

    @GetMapping("/fetch")
    public UserEntity findUserByMobileNumber(@RequestParam
                                             @Pattern(regexp = "[0-9]{10}", message = "Mobile Numbers need to have 10 digits")
                                             String mobile) {
        return userService.getUserByMobileNumber(mobile);
    }

}