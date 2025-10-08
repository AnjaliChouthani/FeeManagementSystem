package com.example.feemanagementsystem.repository;

import com.example.feemanagementsystem.entity.FeeStructure;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<FeeStructure,Long> {

    Optional<FeeStructure> findByStandard(@NotBlank String standard);
}
