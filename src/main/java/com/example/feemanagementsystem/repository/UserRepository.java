package com.example.feemanagementsystem.repository;

import com.example.feemanagementsystem.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface UserRepository extends JpaRepository<Users,Long> {

   Optional<Users> findByUsername(String username);

   Optional<Users> findByEmail(String email);
}
