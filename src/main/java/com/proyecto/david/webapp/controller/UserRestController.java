package com.proyecto.david.webapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.david.webapp.models.User;
import com.proyecto.david.webapp.models.dto.UserDto;


@RestController
@RequestMapping("/api")
public class UserRestController {

    @GetMapping(path = "/details")
    public UserDto details(){

        UserDto userDto = new UserDto(null, null);
        User user = new User("David", "Martinez", "david@gmail.com", 30);
        userDto.setUser(user);
        userDto.setTitle("Hola Mundo Spring Boot");

        // Map<String, Object> body = new HashMap<>();
        // body.put("tittle", "Hola Mundo Spring Boot");
        // body.put("user", user);
        // body.put("email", "david@gmail.com");

        return userDto;
    }

    @GetMapping(path = "/list")
    public List<User> list(){
        User user = new User("David", "Martinez", "david@gmail.com", 30);
        User user2 = new User("Belen", "Marquez", "belen@gmail.com", 28);
        User user3 = new User("John", "Danny", "john@danny.com", 35);

        List<User> users = new ArrayList<>();
        users.add(user);
        users.add(user2);
        users.add(user3);

        return users;
    }
    
    @GetMapping(path = "/details-map")
    public Map<String, Object> detailsMap(Model model){

        User user = new User("David", "Martinez", "david@gmail.com", 30);

        Map<String, Object> body = new HashMap<>();

        body.put("tittle", "Hola Mundo Spring Boot");
        body.put("user", user);
        body.put("email", "david@gmail.com");

        return body;
    }

}
