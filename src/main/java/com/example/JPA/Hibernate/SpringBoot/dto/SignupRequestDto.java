package com.example.JPA.Hibernate.SpringBoot.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.example.JPA.Hibernate.SpringBoot.entity.type.RoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequestDto {
    private String username;
    private String password;
    private String name;

    @JsonAlias("role")
    private Set<RoleType> roles = new HashSet<>();
}
