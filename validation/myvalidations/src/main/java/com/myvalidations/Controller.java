package com.myvalidations;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class Controller {

    @PostMapping("/add")
    public ResponseEntity<String> postMethodName(@Valid @RequestBody User user) {
        System.out.println(user);
        return ResponseEntity.ok("User Created");
    }
    

}
