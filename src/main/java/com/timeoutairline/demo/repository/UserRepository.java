package com.timeoutairline.demo.repository;

import com.timeoutairline.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}