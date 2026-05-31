package com.demo.user.service.services;

import com.demo.user.service.entites.User;

import java.util.List;

public interface UserServices {


    User saveUser(User user);

    List<User> getAllUsers();

    User getUserById(String id);

    User UpdateUser(User user);
}
