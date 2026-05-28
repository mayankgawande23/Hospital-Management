package com.example.JPA.Hibernate.SpringBoot.Controller;

import com.example.JPA.Hibernate.SpringBoot.Respository.UserRepository;
import com.example.JPA.Hibernate.SpringBoot.entity.User;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AdminController {

    private final UserRepository userRepository;

    public AdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/admin")
    public ResponseEntity<String> admin(){
        return ResponseEntity.ok().body("admin page");
    }

    @GetMapping("/doctor")
    public ResponseEntity<String> doctor(){
        return ResponseEntity.ok().body("doctor page");
    }

    @GetMapping("/user")
    public ResponseEntity<String> user(){
       List<User> user = userRepository.findAll();
        return ResponseEntity.ok().body("user");
    }

    @GetMapping("/public/patient")
    public ResponseEntity<String> patient(){
        return ResponseEntity.ok().body("patient page");
    }

    @GetMapping("/admin/patient")
    public ResponseEntity<String> adminpatient(){
        return ResponseEntity.ok().body("admin/patient page");
    }
}
