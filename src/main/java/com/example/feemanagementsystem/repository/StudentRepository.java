package com.example.feemanagementsystem.repository;

import com.example.feemanagementsystem.entity.Student;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
   // Optional<Student> findByNameAndCurrStandardAndPhoneNumberAndFatherNameAndMotherNameAndAddress(@NotBlank(message = "pls fill student name ") String name, @NotBlank(message = "pls fill student class ") String currStandard, @NotBlank(message = "pls fill the phone number ") @Pattern(regexp = "^[6-9]\\d{9}$") String phoneNumber, @NotBlank(message = "father name cannot be null") String fatherName, @NotBlank(message = "pls fill mother name ") String motherName, @NotBlank(message = "pls fill address ") String address);

    Optional<Student> findByEmailAndCurrStandard(@Pattern(regexp="^[a-zA-Z0-9._+-]+@gmail\\.com$") String email, @NotBlank(message = "pls fill student class ") String currStandard);

    List<Student> findByCurrStandard(String currStandard);

    Optional<Student> findByNameAndEmailAndCurrStandard(String name, String email, String currStandard);
}
