package com.lwankss.user.service.controller;

import com.lwankss.user.service.entities.User;
import com.lwankss.user.service.service.UserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> saveUser(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.saveUser(user));
    }

    @GetMapping
    //@CircuitBreaker(name = "ratingHotelBreaker", fallbackMethod = "fallbackUserRating")
    //@Retry(name = "ratingHotelBreaker", fallbackMethod = "fallbackUserRating")
    @RateLimiter(name = "ratingHotelBreaker", fallbackMethod = "fallbackUserRating")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
    }


    public ResponseEntity<List<User>> fallbackUserRating(Exception e) {
        log.error("Fallback method called, cause: ", e.getMessage());
        List<User> userList = new ArrayList<>();
        userList.add(User.builder().id("ASDFG-67531-IUYTR").name("Fallback User").email("sample@mail.com").about("Sample User").ratings(new ArrayList<>()).build());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(userList);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable String userId) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUserById(userId));
    }

    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(user));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
