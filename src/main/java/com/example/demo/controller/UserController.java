package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;

@RestController
@RequestMapping("/users")
public class UserController {
    
    // Base de datos temporal
    private List<User> users = new ArrayList<>();

    public UserController(){
        // Datos iniciales
        users.add(new User(1,"Javier"));
        users.add(new User(2,"Juan"));

    }

    @GetMapping
    public List<User> getAll(){
        return users;
    }
    
    @GetMapping("/{id}")
    public User getById(@PathVariable int id) {
        return users.stream()
            .filter(u -> u.getId() == id)
            .findFirst()
            .orElse(null);
    }

    @PostMapping
    public User create(@RequestBody User body){
        int newId = users.size() + 1;
        User newUser = new User(newId, body.getName());
        users.add(newUser);
        return newUser;
    }

    @DeleteMapping("/{id}")
    public String delete (@PathVariable int id){
        users.removeIf(u -> u.getId() == id);
        return "Usuario Eliminado";
    }

    


}
