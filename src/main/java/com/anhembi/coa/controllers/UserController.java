package com.anhembi.coa.controllers;

import com.anhembi.coa.entities.User;
import com.anhembi.coa.requests.ChangeUserAccessInput;
import com.anhembi.coa.requests.CreateUserInput;
import com.anhembi.coa.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController {
    public UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public ResponseEntity<User> createTask(@RequestBody CreateUserInput createUserInput) {
        User userCreated = userService.create(createUserInput.toUser());

        return new ResponseEntity<>(userCreated, HttpStatus.CREATED);
    }


    @GetMapping("/users")
    public ResponseEntity<List<User>> allUsers() {
        List<User> users = userService.findAll();

        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> oneTask(@PathVariable int id) {
        Optional<User> optionalUser = userService.findById(id);

        if (optionalUser.isPresent()) {
            return new ResponseEntity<>(optionalUser.get(), HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @PatchMapping("/users/{id}")
    public ResponseEntity<User> updateTask(@PathVariable int id, @RequestBody ChangeUserAccessInput changeUserAccessInput) {
        Optional<User> optionalUser = userService.findById(id);

        if (optionalUser.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        User userToUpdate = optionalUser.get();

        userToUpdate.setStatus(changeUserAccessInput.access());

        User userUpdated = userService.update(userToUpdate);

        return new ResponseEntity<>(userUpdated, HttpStatus.OK);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable int id) {
        userService.delete(id);

        return ResponseEntity.noContent().build();
    }
}