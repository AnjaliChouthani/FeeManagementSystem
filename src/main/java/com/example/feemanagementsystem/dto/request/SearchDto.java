package com.example.feemanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchDto {
    @NotBlank
    String name;
    @NotBlank
    @Pattern(regexp="^[a-zA-Z0-9._+-]+@gmail\\.com$")
    String email;
    @NotBlank
    String currStandard;
}
