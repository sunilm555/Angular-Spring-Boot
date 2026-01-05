package com.mindcraft.responseDTO;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmployeeResponse {

    private Long id;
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
