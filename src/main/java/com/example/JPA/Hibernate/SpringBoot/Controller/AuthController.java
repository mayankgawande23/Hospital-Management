package com.example.JPA.Hibernate.SpringBoot.Controller;

import com.example.JPA.Hibernate.SpringBoot.Service.AuthService;
import com.example.JPA.Hibernate.SpringBoot.dto.LoginRequestDto;
import com.example.JPA.Hibernate.SpringBoot.dto.LoginResponsedto;
import com.example.JPA.Hibernate.SpringBoot.dto.SignupRequestDto;
import com.example.JPA.Hibernate.SpringBoot.dto.SignupResponsedto;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
//@NoArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponsedto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponsedto> signup (@RequestBody SignupRequestDto signUpdto){
       return  ResponseEntity.ok(authService.signup(signUpdto));
    }

}
