package com.example.feemanagementsystem.entity;

import com.example.feemanagementsystem.enums.PaymentMode;
import com.example.feemanagementsystem.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Transaction extends Auditable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   private Double  amount;
   private String transactionId;
   private Double dueAmount;
   @Enumerated(EnumType.STRING)
   private PaymentMode mode;
   @Enumerated(EnumType.STRING)
   private PaymentStatus status;
   @ManyToOne
   @JoinColumn(name = "student_id")
   private Student student;
   //error saari jaye agar kuch bhi invalid
   public String remark;
   private String cardNumber;
   private String cardHolderName;
   private String upivpa;
   private String receiptNumber;
}
