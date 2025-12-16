package com.timeoutairline.demo.repository;

import com.timeoutairline.demo.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}