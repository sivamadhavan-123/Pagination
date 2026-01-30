package com.example.Pagination.Controller;

import com.example.Pagination.APIResponse;
import com.example.Pagination.Model.User;
import com.example.Pagination.Sevice.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("users")
public class UserController {
    @Autowired
    UserService userService;


    @GetMapping
    public List<User> getUser(){
        return userService.getUser();
    }


    @PostMapping
    public String createUser(@RequestBody User user){
        userService.createUser(user);
        return  "user created";
    }
    @GetMapping("/{userId}")
    public User getUserById(@PathVariable Long userId){

        return userService.getUserBYId(userId);
    }
    @GetMapping("pagination/{offset}/{pageSize}")
    public APIResponse<Page<User>> getUserWithPagination(@PathVariable int offset, @PathVariable int pageSize){
        Page<User> user=userService.getUserWithPagination(offset, pageSize);
        return new APIResponse<>(user.getSize(),user);
    }

    @PutMapping("/{userId}")
    public User updateUser(@PathVariable Long userId,@RequestBody User user){
        return userService.updateUser(userId,user);
    }
    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable Long userId){
         userService.deleteUser(userId);
        return "user deleted";
    }



}
