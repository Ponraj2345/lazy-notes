package com.ponraj.lazy_notes.service;

import com.ponraj.lazy_notes.config.JwtService;
import com.ponraj.lazy_notes.dto.SigninUserDTO;
import com.ponraj.lazy_notes.dto.SignupUserDTO;
import com.ponraj.lazy_notes.entity.User;
import com.ponraj.lazy_notes.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public User signupUser(SignupUserDTO userDTO){
        if(userRepository.existsByUsername(userDTO.getUsername())){
            throw new RuntimeException("User is already exists. Please login if you are the user, or choose a different name");
        }
        if(!userDTO.getPassword().equals(userDTO.getConfirmPassword())){
            throw new RuntimeException("Password mismatch between password and confirm password");
        }
        try{
            User user=dtoToEntity(userDTO);
            userRepository.save(user);
            return user;
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException(e);
        }
    }

    public Map<String,String> signinUser(SigninUserDTO userDTO){
        if(!userRepository.existsByUsername(userDTO.getUsername())){
            throw new RuntimeException("We don't have this User information, please register yourself");
        }
        try{
          Authentication authentication=authenticationManager.authenticate(
                  new UsernamePasswordAuthenticationToken(
                          userDTO.getUsername(),
                          userDTO.getPassword()
                  )
          );
            User user=userRepository.findByUsername(userDTO.getUsername()).get();
            Map<String, String> response = new HashMap<>();
            String token=jwtService.generateToken(user);
            response.put("token", token);
            return response;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private User dtoToEntity(SignupUserDTO userDTO){
        User user=new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        return user;

    }
}
