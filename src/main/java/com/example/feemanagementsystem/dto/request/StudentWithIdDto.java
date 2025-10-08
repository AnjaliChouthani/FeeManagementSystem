package com.example.feemanagementsystem.dto.request;

import com.example.feemanagementsystem.enums.CurrStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentWithIdDto {
   private Long id;
    @NotBlank(message = "pls fill student name ")
    private String name;
    @NotBlank(message = "pls fill student class ")
    private String currStandard;
    @NotBlank(message = "pls fill the phone number ")
    @Pattern(regexp = "^[6-9]\\d{9}$")
    private String phoneNumber;
    @NotNull(message = "pls fill")
    private CurrStatus currStatus;
    @NotBlank(message = "father name cannot be null")
    private String fatherName;
    @NotBlank(message = "pls fill mother name ")
    private String motherName;
    @NotBlank(message = "pls fill address ")
    private String address;
    @Pattern(regexp="^[a-zA-Z0-9._+-]+@gmail\\.com$")
    private String email;
}
