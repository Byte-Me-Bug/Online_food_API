package com.example.online_food.service;


import com.example.online_food.entity.User;
import com.example.online_food.repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class UserService {


    private final UserRepository userRepository;


    public UserService(UserRepository userRepository){

        this.userRepository = userRepository;

    }


    public User saveUser(User user){

        return userRepository.save(user);

    }


}