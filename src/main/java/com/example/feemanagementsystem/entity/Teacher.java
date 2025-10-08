package com.example.feemanagementsystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Teacher extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String address;
    @Column(unique = true)
    private String email;
    private Double salary;
    private String specialisedSubject;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "users_id",unique = true,nullable = false)
    private Users users;
}
