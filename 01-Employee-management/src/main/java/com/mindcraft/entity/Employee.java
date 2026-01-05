package com.mindcraft.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "EMPLOYEE_PERSONAL_DTL")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String empId;

    private String empName;

    private String adhar;

    private String email;

    private String phone;

    private String gender;

    private String address;

    private String state;

    private String country;
}
