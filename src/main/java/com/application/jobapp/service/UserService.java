package com.application.jobapp.service;

import com.application.jobapp.dto.UserRequest;
import com.application.jobapp.model.User;
import com.application.jobapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
    public String saveUser(UserRequest userRequest) {
        User user = new User();
      if(userRepository.findByUsername(userRequest.getUsername())!=null){
          return "User with this User name already exists";
      }
        if(userRepository.findByEmail(userRequest.getEmail())!=null){
            return "User with this email already exists";
        }
        if(userRepository.findByNumber(userRequest.getNumber())!=null){
            return "User with this Phone already exists";
        }
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setNumber(userRequest.getNumber());
        user.setPassword(encoder.encode(userRequest.getPassword()));
        user.setRole("USER");
        userRepository.save(user);
        return "User registered successfully";
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username);

    }

}