package com.example.projectuserservice.controllers;

import com.example.projectuserservice.dtos.SignUpRequestDto;
import com.example.projectuserservice.dtos.UserDto;
import com.example.projectuserservice.models.User;
import com.example.projectuserservice.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/signup")
    public UserDto signUp(@RequestBody SignUpRequestDto requestDto) {
        User user = userService.signUp(
                requestDto.getEmail(),
                requestDto.getName(),
                requestDto.getPassword()
        );

        return UserDto.from(user);
    }

}
