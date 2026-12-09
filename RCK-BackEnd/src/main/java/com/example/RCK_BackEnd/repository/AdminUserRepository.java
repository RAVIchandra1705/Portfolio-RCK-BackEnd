package com.example.RCK_BackEnd.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RCK_BackEnd.entity.AdminUser;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {
 Optional<AdminUser> findByUsername(String username);
}
