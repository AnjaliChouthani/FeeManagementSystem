package com.example.feemanagementsystem.dto.request;



import com.example.feemanagementsystem.enums.PaymentMode;
import com.example.feemanagementsystem.enums.PaymentStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentWithoutIdDto {

    @NotBlank
  private String transactionId;
    @NotNull
    @Positive
    private Double amount;
    @NotNull
    @Positive
    private Double dueAmount;
    @NotNull
    private PaymentMode mode;
    @NotNull
    private PaymentStatus status;
}
