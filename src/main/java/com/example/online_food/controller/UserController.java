package com.example.online_food.controller;


import com.example.online_food.entity.User;
import com.example.online_food.service.UserService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController {


    private final UserService userService;


    public UserController(UserService userService){

        this.userService = userService;

    }


    @PostMapping("/register")
    public User register(@RequestBody User user){

        return userService.saveUser(user);

    }

}