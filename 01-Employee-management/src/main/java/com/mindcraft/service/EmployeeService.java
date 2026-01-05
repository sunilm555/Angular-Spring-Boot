package com.mindcraft.service;


import com.mindcraft.requestDTO.EmployeeRequest;
import com.mindcraft.responseDTO.ApiResponse;
import com.mindcraft.responseDTO.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    ApiResponse<EmployeeResponse> createEmployee(EmployeeRequest request);

    ApiResponse<List<EmployeeResponse>> getAllEmployees();

    ApiResponse<List<EmployeeResponse>> searchEmployees(String search);


}
