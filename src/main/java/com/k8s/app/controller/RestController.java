package com.k8s.app.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.web.bind.annotation.RestController
public class RestController {

    @GetMapping("v1")
    public ResponseEntity<String> getMessage1() {
        return new ResponseEntity<String>("<p style=color:green;font-size:50px;>Welcome to k8s application.</p>", HttpStatus.OK);
    }

    @GetMapping("v2")
    public ResponseEntity<String> getMessage2() {
        return new ResponseEntity<String>("<p style=color:red;font-size:50px;>Welcome to k8s application.</p>", HttpStatus.OK);
    }
}
