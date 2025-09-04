package com.rodiugurlu.newbackend.repository;

import com.rodiugurlu.newbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
}
