package com.demo.user.service.controllers;

import com.demo.user.service.entites.User;
import com.demo.user.service.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserServices userServices;

    @PostMapping
    public ResponseEntity<User>createUser(@RequestBody User user){
        User user1 =userServices.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }


    @GetMapping
    public ResponseEntity<List<User>>getAllUsers(){
        List<User> users= userServices.getAllUsers();
        return ResponseEntity.ok(users);
    }


    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable String id){
        User user= userServices.getUserById(id);
        return ResponseEntity.ok(user);
    }




}
