package com.lwankss.user.service.service.impl;

import com.lwankss.user.service.entities.Hotel;
import com.lwankss.user.service.entities.Ratings;
import com.lwankss.user.service.entities.User;
import com.lwankss.user.service.exception.ResourceNotFoundException;
import com.lwankss.user.service.external.services.HotelService;
import com.lwankss.user.service.external.services.RatingService;
import com.lwankss.user.service.repository.UserRepository;
import com.lwankss.user.service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private RatingService ratingService;

    @Autowired
    private HotelService hotelService;

    @Override
    public User saveUser(User user) {
        String uuid = UUID.randomUUID().toString(); // to generate unique id
        user.setId(uuid);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();

        users = users.parallelStream().map(user -> {
            List<Ratings> ratingsList = ratingService.getAllRatingsOfUser(user.getId());
            ratingsList = ratingsList.parallelStream().map(rating -> {
                Hotel hotel = hotelService.getHotel(rating.getHotelId());
                rating.setHotel(hotel);
                return rating;
            }).collect(Collectors.toList());
            user.setRatings(ratingsList);
            return user;
        }).collect(Collectors.toList());

         return  users;
    }

    @Override
    public User getUserById(String userId) {
        return userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
    }

    @Override
    public User updateUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(String userId) {
        userRepository.deleteById(userId);
    }
}
