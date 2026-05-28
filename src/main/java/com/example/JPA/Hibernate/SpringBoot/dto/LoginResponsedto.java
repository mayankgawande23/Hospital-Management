package com.example.JPA.Hibernate.SpringBoot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponsedto {
    String jwt;
    Long userId;
}
