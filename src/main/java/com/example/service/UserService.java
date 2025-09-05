package com.example.service;

import com.example.model.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {

    void save(User user);          // create
    void update(User user);        // update
    void delete(Long id);          // delete
    User findById(Long id);        // read by id
    List<User> findAll();          // read all
    User findByUsername(String username);
}



