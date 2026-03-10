package com.ErrorHandling.ErrorHandling.service;


import com.ErrorHandling.ErrorHandling.dao.User;
import com.ErrorHandling.ErrorHandling.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedList;

@Service
public class UserService {

    @Autowired
    UserRepository userrepo;
    public User findByName(String userName){
        System.out.println("service - searching for " + userName);
        return userrepo.findByName(userName);
    }
    public LinkedList<User> findLikeUser(String userName){
        System.out.println("userservice - fidning the user");
        return userrepo.findLikeUser(userName);
    }
}
