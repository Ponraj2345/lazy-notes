package com.ponraj.lazy_notes.controller;

import com.ponraj.lazy_notes.dto.SigninUserDTO;
import com.ponraj.lazy_notes.dto.SignupUserDTO;
import com.ponraj.lazy_notes.entity.User;
import com.ponraj.lazy_notes.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/lazy-notes")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> signupUser(@RequestBody @Valid SignupUserDTO userDTO) {
        return new ResponseEntity<>(userService.signupUser(userDTO), HttpStatus.OK);
    }

    @PostMapping("/signin")
    public ResponseEntity<Map> signinUser(@RequestBody @Valid SigninUserDTO userDTO) {
        return new ResponseEntity<>(userService.signinUser(userDTO), HttpStatus.OK);
    }

}
