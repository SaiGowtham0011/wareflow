package com.vexa.warehouse_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.vexa.warehouse_management.Model.Status;
import com.vexa.warehouse_management.Model.Login;
import com.vexa.warehouse_management.Model.User;
import com.vexa.warehouse_management.Service.UserService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/adduser")
    public User addUser(@RequestBody User user) {
        System.out.println("FULL OBJECT: " + user);
        System.out.println("USERNAME: " + user.getUsername());
        return service.addUser(user);
    }

    @GetMapping("/getbyrole/{role}")
    public List<User> getUsersByRole(@PathVariable User.Role role) {
        return service.getUsersByRole(role);
    }
    
    @PostMapping("/login")
    public Status  login (@RequestBody Login res) {
        User user = service.getUserByUsername(res.username);
        if(user.getPassword().equals(res.password)) {
        	return new Status(user.getRole() +"");
        }else {
        	return new Status("wrong");
         }
        
    }


    @PutMapping("/updateuser/{username}")
    public User updateUser(@PathVariable String username, @RequestBody User user) {
        return service.updateUser(username, user);
    }
    

    @DeleteMapping("/deleteuser/{username}")
    public User deleteUser(@PathVariable String username) {
        return service.deleteUser(username);
    }
}