package com.myexception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/{id}")
    public ResponseEntity<Map<String,String>> getData(@PathVariable int id){
        if(id==0)
            throw new UserNotFoundException(id);
        else
            // return ResponseEntity.status(HttpStatus.OK).body("User");
            return ResponseEntity.status(HttpStatus.OK).body(Map.of("message","v"));
    }
}
