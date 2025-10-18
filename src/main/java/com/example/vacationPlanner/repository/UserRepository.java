package com.example.vacationPlanner.repository;

import java.util.Optional;

import com.example.vacationPlanner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {}
