package com.example.feemanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class FeeStructureWithoutIdDto {
    @NotBlank(message = "pls fill the standard ")
    private String standard;
    private String year;

    @Positive
    private Double examFee;
    @Positive
    private Double otherCharges;
    @NotNull
    @Positive
    private Double monthlyFee;
}
