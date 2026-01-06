package com.hms.controller;

import com.hms.dto.UserCreationRequest;
import com.hms.entity.User;
import com.hms.entity.UserProfile;
import com.hms.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/user")
@Slf4j
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @PostMapping
    @Transactional
    public User create(@RequestBody UserCreationRequest req) {

        User user = new User();
        user.setEmail(req.getEmail());
        user.setName(req.getName());

        UserProfile profile = new UserProfile();
        profile.setAddress(req.getAddress());
        profile.setPhone(req.getPhone());

        user.setProfile(profile);
        return userRepository.save(user);
    }

    @GetMapping
    public List<User> getAll() {
        List<User> result = userRepository.findAll();
        return result;
    }

    @GetMapping(params = "userId")
    public User getById(@RequestParam("userId") Long id){
        return userRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User Not Found"
                )
        );
    }

}
