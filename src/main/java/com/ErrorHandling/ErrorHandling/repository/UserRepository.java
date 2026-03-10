package com.ErrorHandling.ErrorHandling.repository;


import com.ErrorHandling.ErrorHandling.dao.User;
import org.springframework.stereotype.Repository;

import java.util.LinkedList;

@Repository
public class UserRepository {

    LinkedList<User> usersList=new LinkedList();

    public UserRepository(){
        User u=new User("pooja", "123", "bangalore", "9636377227", "pooja@gmail.com");
        usersList.add(u);
        u=new User("manjunath", "123", "bangalore", "9636377227", "pooja@gmail.com");
        usersList.add(u);
        u=new User("chinmayi", "123", "bangalore", "9636377227", "pooja@gmail.com");
        usersList.add(u);

        }
        public LinkedList<User> findAll(){
            System.out.println(usersList);
            return usersList;
        }
        public User findByName(String userName){
        for(User usr: usersList)
        {
            if(usr.getUserName().equals(userName))
                return usr;
        }
        return null;
        }

        public boolean insert(User u){
        return usersList.add(u);
        }

    public LinkedList<User> findLikeUser(String userName) {
        LinkedList <User> ulist=new LinkedList();
        for (User u : usersList){
            if(u.getUserName().startsWith(userName))
                ulist.add(u);
        }
        return ulist;
    }
}
