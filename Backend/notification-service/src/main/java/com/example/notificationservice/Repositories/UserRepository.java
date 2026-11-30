package com.example.notificationservice.Repositories;

import com.example.notificationservice.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}