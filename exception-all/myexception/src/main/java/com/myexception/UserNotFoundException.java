package com.myexception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(int id){
        super("User not found with id "+id);
    }    
}