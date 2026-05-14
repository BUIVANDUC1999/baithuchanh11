package com.example.Artifact.service;

import com.example.Artifact.entity.User;
import com.example.Artifact.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    public List<User> searchUsers(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return userRepository.findAll();
        }
        return userRepository.findByNameContainingIgnoreCase(keyword.trim());
    }


    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }


    public void saveUser(User user) throws Exception {

        if (user.getId() == null) {
            if (userRepository.existsByName(user.getName())) {

                throw new Exception("Unable to create. A User with name " + user.getName() + " already exist");
            }
        }

        else {
            User existingUser = userRepository.findById(user.getId()).orElse(null);

            if (existingUser != null && !existingUser.getName().equalsIgnoreCase(user.getName())) {
                if (userRepository.existsByName(user.getName())) {
                    throw new Exception("Unable to update. A User with name " + user.getName() + " already exist");
                }
            }
        }


        userRepository.save(user);
    }


    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }
}