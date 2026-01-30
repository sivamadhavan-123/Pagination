package com.example.Pagination.Sevice;

import com.example.Pagination.Exception.UserNotFound;
import com.example.Pagination.Model.User;
import com.example.Pagination.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;


    public void createUser(User user) {
        userRepo.save(user);
    }

    public Page<User> getUserWithPagination(int offset, int pageSize){
        Page<User>user= userRepo.findAll(PageRequest.of(offset, pageSize));
        return user;
    }

    public List<User> getUser() {
       return userRepo.findAll();
    }

    public User getUserBYId(Long userId) {
      return   userRepo.findById(userId).orElse(new User());
    }

    public User updateUser(Long userId, User user) {
        User modifyUser=userRepo.findById(userId).orElseThrow(()->new UserNotFound("User not found with id ="+userId));
        modifyUser.setUserName(user.getUserName());
        modifyUser.setUserEmailId(user.getUserEmailId());
        modifyUser.setUserPhoneNo(user.getUserPhoneNo());
        return userRepo.save(modifyUser);
    }

    public void deleteUser(Long userId) {
        User findUser=userRepo.findById(userId).orElseThrow(()->new UserNotFound("user not found with id :"+ userId));
        userRepo.deleteById(findUser.getUserId());
    }
}
