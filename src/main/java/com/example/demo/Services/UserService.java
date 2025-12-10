package com.example.demo.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Repositories.UserRepositories;
import com.example.demo.Models.User;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepositories userRepository;

    public List<User> getAll() {
        return userRepository.findAll();
    }
    public String addUser(User user) {
        userRepository.save(user);
        return "success";
    }

    public String deleteUser(Integer userId) {
        userRepository.deleteById(userId);
        return "success";
    }

}