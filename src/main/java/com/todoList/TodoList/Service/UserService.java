package com.todoList.TodoList.Service;

import com.todoList.TodoList.Model.User;
import com.todoList.TodoList.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User saveUser(User user) {
       return userRepository.save(user);
    }

    public User getUser(Integer id) {
        return userRepository.findById(id).orElseThrow(()->new RuntimeException("No user found for id = "+id));
    }
}
