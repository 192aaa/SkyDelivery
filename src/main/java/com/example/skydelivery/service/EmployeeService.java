package com.example.skydelivery.service;

import com.example.skydelivery.dto.EmployeeLoginDTO;
import com.example.skydelivery.entity.Employee;
import com.example.skydelivery.vo.EmployeeLoginVO;

public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO 登录DTO
     * @return 登录VO
     */
    EmployeeLoginVO login(EmployeeLoginDTO employeeLoginDTO);
}
