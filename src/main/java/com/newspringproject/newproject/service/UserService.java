package com.newspringproject.newproject.service;

import com.newspringproject.newproject.entity.User;
import com.newspringproject.newproject.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Save User
    public void saveUser(User user) {
        userRepository.save(user);
    }

    // Get All Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get User By Id
    public Optional<User> getUserById(ObjectId id) {
        return userRepository.findById(id);
    }

    // Delete User
    public void deleteUser(ObjectId id) {
        userRepository.deleteById(id);
    }

    public User findByUserName(String username){
        return  userRepository.findByUsername(username);
    }
}

