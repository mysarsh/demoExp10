package com.example.demo.Controllers;
import com.example.demo.Models.User;
import com.example.demo.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    UserService service;
    @RequestMapping("/users")
    public List<User> getAllUsers(){
        return service.getAll();

    }
    @PostMapping("/users")
    public String addOne(@RequestBody User user) {
        return service.addUser(user);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable("id") Integer userId) {
        service.deleteUser(userId);
        return ResponseEntity.ok("User deleted successfully");
    }

}
