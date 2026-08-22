package com.example.Product.Controller;

import com.example.Product.Dto.UserDto;
import com.example.Product.Entity.Product;
import com.example.Product.Entity.User;
import com.example.Product.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

//    post

    @PostMapping()
    public User addUser(@RequestBody UserDto userDto){
        return userService.addUser(userDto);
    }

//    get
    @GetMapping()
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

//    get by id
    @GetMapping("/{id}")
    public User getUserId(@PathVariable int id){
        return userService.getUserId(id);
    }

//    delete
    @DeleteMapping("/{id}")
    public  String deleteUser(@PathVariable int id){
        return userService.deleteUser(id);
    }

//    put
    @PutMapping("/{id}")
    public String putUser(@RequestBody UserDto userDto , @PathVariable int id){
        return userService.putUser(userDto , id);
    }

//    patch
    @PatchMapping("/{id}")
    public String patchUser(@RequestBody UserDto userDto , @PathVariable int id){
        return userService.patchUser(userDto , id);
    }


}
