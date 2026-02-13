package dev.java10x.PersonaAPI.controller;

import dev.java10x.PersonaAPI.model.User;
import dev.java10x.PersonaAPI.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    //injecao de dependencia aqui
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }



    @GetMapping
    public List<User> getAll() {return userService.getAll();}


    @PostMapping
    public User create(@RequestBody User user){return userService.save(user);}

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        userService.delete(id);
    }
}
