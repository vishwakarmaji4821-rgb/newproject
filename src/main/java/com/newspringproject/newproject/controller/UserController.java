package com.newspringproject.newproject.controller;

import com.newspringproject.newproject.entity.User;
import com.newspringproject.newproject.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

    @RestController
    @RequestMapping("/users")
    public class UserController {

        @Autowired
        private UserService userService;

        // Get All Users
        @GetMapping
        public List<User> getAllUsers() {

            return userService.getAllUsers();
        }

        // Create User
        @PostMapping
        public void createUser(@RequestBody User user) {

            userService.saveUser(user);
        }

        // Get User By Id
        @GetMapping("/{id}")
        public Optional<User> getUserById(@PathVariable ObjectId id) {

            return userService.getUserById(id);
        }

        @PutMapping("/{userName}")
        public ResponseEntity<?> updateUser(@RequestBody User user, @PathVariable String userName){
            User userInDb  = userService.findByUserName(userName);
            if (userInDb != null){
                userInDb.setUsername(user.getUsername());
                userInDb.setPassword(user.getPassword());
                userService.saveUser(userInDb);
            }
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        // Delete User
        @DeleteMapping("/{id}")
        public void deleteUser(@PathVariable ObjectId id) {

            userService.deleteUser(id);
        }
    }

