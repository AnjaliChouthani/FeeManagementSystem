package com.example.feemanagementsystem.dto.request;


import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TeacherWithIdDto {
    @NotNull
   private Long id;
    @NotBlank
    private String name;
    private String address;
    @Column(unique = true)
    @NotBlank
    @Pattern(regexp="^[a-zA-Z0-9._+-]+@gmail\\.com$")
    private String email;
    @NotNull
    private Double salary;
    @NotBlank
    private String specialisedSubject;
}
