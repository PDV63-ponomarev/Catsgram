package com.example.catsgram.controller;

import com.example.catsgram.dao.UserDao;
import com.example.catsgram.model.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao){
        this.userDao = userDao;
    }

    public Optional<User> findUserById(String id){
        return userDao.findUserById(id);
    }
}