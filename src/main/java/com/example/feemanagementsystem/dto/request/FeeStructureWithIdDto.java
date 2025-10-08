package com.example.feemanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FeeStructureWithIdDto {
    @NotNull
    private Long id;
    @NotBlank
    private String standard;
    @NotBlank
    private String year;
    @NotNull
    @Positive
    private Double examFee;
    @NotNull
    @Positive
    private Double totalFee;
    @NotNull
    @Positive
    private Double otherCharges;
    @NotNull
    @Positive
    private Double monthlyFee;
}
