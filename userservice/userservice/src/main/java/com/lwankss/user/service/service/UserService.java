package com.lwankss.user.service.service;

import com.lwankss.user.service.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    User getUserById(String userId);

    User updateUser(User user);

    void deleteUser(String userId);
}
