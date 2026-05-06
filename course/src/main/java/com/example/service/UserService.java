package com.example.map.service;

import com.example.map.entity.User;
import com.example.map.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    //get all users
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    //add user
    public User createUser(User user) {
        return userRepository.save(user);
    }

    //update user
    public User updateUser(Long id, User updatedUser) {

        User user = getUser(id);

        user.setUsername(updatedUser.getUsername());
        user.setEmail(updatedUser.getEmail());

        return userRepository.save(user);
    }

    //get user by id
    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    //delete user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
