package com.example.Pagination.Exception;

public class UserNotFound extends RuntimeException{
    public  UserNotFound(String message){
        super(message);
    }
}
