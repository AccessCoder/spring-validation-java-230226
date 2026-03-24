package org.example.springvalidation.service;

import org.example.springvalidation.UserRepo;
import org.example.springvalidation.exceptions.UserNotFoundException;
import org.example.springvalidation.model.UserData;
import org.example.springvalidation.model.UserEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final IdService idService;

    public UserService(UserRepo userRepo, IdService idService) {
        this.userRepo = userRepo;
        this.idService = idService;
    }

    public List<UserEntity> getAllUsers(){
        return userRepo.findAll();
    }

    public UserEntity getUserById(String id) throws UserNotFoundException {
        return userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User with Id: " + id + " not found"));
    }

    public UserEntity saveNewUser(UserData newUser){
        UserEntity tempUser = UserEntity.builder()
                .id(idService.createId())
                .email(newUser.getEmail())
                .firstName(newUser.getFirstName())
                .lastName(newUser.getLastName())
                .mobileNumber(newUser.getMobileNumber())
                .build();
        return userRepo.save(tempUser);
    }

    public UserEntity getUserByMobileNumber(String mobile) throws UserNotFoundException {
        return userRepo.findByMobileNumber(mobile)
                .orElseThrow(() -> new UserNotFoundException("User with mobileNumber: " + mobile + " not found"));
    }
}
