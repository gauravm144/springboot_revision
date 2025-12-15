package com.myexception;

// public class ApiError {
//     private int status;
//     private String message;
//     public ApiError(int status, String message) {
//         this.status = status;
//         this.message = message;
//     }
//     public int getStatus() {
//         return status;
//     }
//     public String getMessage() {
//         return message;
//     }
    // public void setStatus(int status) {
    //     this.status = status;
    // }
    // public void setMessage(String message) {
    //     this.message = message;
    // } 
    
// }
// we are using record insted of class to avoid set it using setter, only use the constructor 
public record ApiError(int status,String message){}