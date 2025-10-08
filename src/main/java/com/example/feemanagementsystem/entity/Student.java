package com.example.feemanagementsystem.entity;

import com.example.feemanagementsystem.enums.CurrStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String currStandard;
    private String phoneNumber;
    @Enumerated(EnumType.STRING)
    private CurrStatus currStatus;
    private String fatherName;
    private String motherName;
    private String address;
    @ManyToOne
    @JoinColumn(name = "fee_id")
    private FeeStructure feeStructure;
    @OneToMany(mappedBy = "student")
    private List<Transaction> feePaymentList;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "users_id",unique = true,nullable = false)
    private Users users;
    private String email;
}
