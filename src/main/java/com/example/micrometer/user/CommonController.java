package com.example.micrometer.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
class CommonController {

    @GetMapping("/hello")
    ResponseEntity<?>  hello(){
        return ResponseEntity.ok().body(Map.of("message", "Hello World!"));
    }
}
