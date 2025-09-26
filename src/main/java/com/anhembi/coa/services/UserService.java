package com.anhembi.coa.services;

import com.anhembi.coa.entities.User;
import com.anhembi.coa.repositories.UserRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User create(User user) {
        return userRepository.save(user);
    }

    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        userRepository.findAll().forEach(users::add);

        return users;
    }

    public Optional<User> findById(int id) {
        return userRepository.findById(id);
    }

    public User update(User userToUpdate) {
        return userRepository.save(userToUpdate);
    }

    public void delete(int id) {
        userRepository.deleteById(id);
    }
}