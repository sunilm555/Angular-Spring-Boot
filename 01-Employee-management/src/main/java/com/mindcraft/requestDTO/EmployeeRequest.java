package com.mindcraft.requestDTO;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeRequest {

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
