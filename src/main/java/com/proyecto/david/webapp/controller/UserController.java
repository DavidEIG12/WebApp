package com.proyecto.david.webapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.proyecto.david.webapp.models.User;


@Controller
public class UserController {

    @GetMapping("/details")
    public String details(Model model){

        User user = new User("David", "Martinez", "david@gmail.com", 30);

        model.addAttribute("title", "Hola Mundo Spring Boot");
        model.addAttribute("user", user);
        return "details";
    }

    @GetMapping("/list")
    public String list (ModelMap model){
        model.addAttribute("title", "Listado de usuarios!");
        return "list";
    }

    @ModelAttribute("users")
    public List<User> usersModel(){

        User user = new User("David", "Martinez", "david@gmail.com", 30);
        User user2 = new User("Belen", "Marquez", "belen@gmail.com", 28);
        User user3 = new User("John", "Danny", "john@danny.com", 35);

        List<User> users = new ArrayList<>();
        users.add(user);
        users.add(user2);
        users.add(user3);

        return users;
    }
}
