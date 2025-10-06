package com.example.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

    @RestController
    public class GreetingsController {
        
        @GetMapping("/hello")
        public String sayHello() {
            return "Hello";
        }
    
//    @PreAuthorize("hasAuthority('USER')")  // hasAuthority will work in case of database Authentication.
    @PreAuthorize("hasAnyAuthority('USER','ADMIN')")  // hasAnyAuthority will work for multiple users.
//    @PreAuthorize("hasRole('USER')")    // hasRole will work in case of In Memory Authentication.
    @GetMapping("/user")
    public String userEndPoint() {
        return "Hello, User!";
    }
    
    @PreAuthorize("hasAuthority('ADMIN')")
//    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminEndPoint() {
        return "Hello, Admin!";
    }
}
