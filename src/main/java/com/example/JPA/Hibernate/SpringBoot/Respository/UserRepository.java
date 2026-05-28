package com.example.JPA.Hibernate.SpringBoot.Respository;

import com.example.JPA.Hibernate.SpringBoot.entity.User;
import com.example.JPA.Hibernate.SpringBoot.entity.type.AuthProviderType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String username);

   Optional<User> findByProviderIdAndProviderType(String providerId, AuthProviderType providerType);
}
