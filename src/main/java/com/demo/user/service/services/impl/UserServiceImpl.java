package com.demo.user.service.services.impl;

import com.demo.user.service.entites.Hotel;
import com.demo.user.service.entites.Rating;
import com.demo.user.service.entites.User;
import com.demo.user.service.exceptions.ResourceNotFoundException;
import com.demo.user.service.repositories.UserRepository;
import com.demo.user.service.repositories.UserRepository;
import com.demo.user.service.services.UserServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserServices {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    private Logger logger= LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User saveUser(User user) {
        String userId = UUID.randomUUID().toString();
        user.setUserId(userId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(String userId) {
        User user= userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException ("User Not found..!!"));
        Rating [] ratingOfUsers=restTemplate.getForObject("http://RATINGSERVICE/ratings/users/"+user.getUserId(), Rating[].class);

        List<Rating> ratings= Arrays.asList(ratingOfUsers);

        logger.info("{checkk}",ratingOfUsers);

        List<Rating> ratingList=ratings.stream().map(rating -> {

            ResponseEntity<Hotel> forEntity=restTemplate.getForEntity("http://HOTELSERVICE/hotels/"+rating.getHotelId(), Hotel.class);
            Hotel hotel=forEntity.getBody();
            rating.setHotel(hotel);
            return rating;
        }).collect(Collectors.toList());

        user.setRatings(ratingList);
        return user;

    }


    @Override
    public User UpdateUser(User user) {
        return null;
    }
}
