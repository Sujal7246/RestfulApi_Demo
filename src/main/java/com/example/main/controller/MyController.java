package com.example.main.controller;


import com.example.main.entities.User;
import com.example.main.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MyController {
    @Autowired
    private UserService userService;

    @PostMapping("/user")
    public User addUserDetails(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/user")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
       User user=userService.getUserById(id).orElse(null);
    if(user!=null){
        return ResponseEntity.ok().body(user);
    }else{
        return ResponseEntity.notFound().build();
    }
    }

    @PutMapping("user/{id}")
    public ResponseEntity<User> updateUserDetails(@PathVariable int id, @RequestBody User user) {
       User updatedUser= userService.updateUser(id,user);
       if(updatedUser!=null){
           return ResponseEntity.ok().body(updatedUser);
       }else{
           return ResponseEntity.notFound().build();
       }
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
       userService.deleteUser(id);
       return ResponseEntity.ok("DELETE SUCCESSFULLY");
    }

}
