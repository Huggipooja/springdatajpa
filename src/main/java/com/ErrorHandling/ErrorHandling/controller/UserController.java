package com.ErrorHandling.ErrorHandling.controller;


import com.ErrorHandling.ErrorHandling.dao.User;
import com.ErrorHandling.ErrorHandling.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.LinkedList;


//no need to use @Requestbody and @Responsebody when we use @RestController
@RestController
public class UserController {

    @Autowired
    UserService userserv;

    @GetMapping("/findUser/{uname}")
    public ResponseEntity<User> findByname(@PathVariable("uname") String userName) {
        User s = userserv.findByName(userName);
        if (s == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(s, HttpStatus.OK);
        }

    }

    @GetMapping("/findLike")
    public ModelAndView findLikeUser(@RequestParam("uname") String userName) {
        LinkedList<User> u = userserv.findLikeUser(userName);
        if (u.size() == 0) {
            ModelAndView mv = new ModelAndView("error");
            mv.addObject("statuscode", HttpStatus.NOT_FOUND);
            mv.addObject("message", "http://localhost:<port>/findUser/" + u + "NOT FOUND");
            return mv;
        } else {
            ModelAndView mv = new ModelAndView("error");
            mv.addObject("statuscode", HttpStatus.OK);
            mv.addObject("message", "Found teh user " + u);
            return mv;
        }
    }
}
