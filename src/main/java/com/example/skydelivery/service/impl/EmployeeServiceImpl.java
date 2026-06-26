package com.example.skydelivery.service.impl;

import com.example.skydelivery.constant.PasswordConstant;
import com.example.skydelivery.constant.StatusConstant;
import com.example.skydelivery.context.BaseContext;
import com.example.skydelivery.dto.EmployeeLoginDTO;
import com.example.skydelivery.entity.Employee;
import com.example.skydelivery.exception.AccountLockedException;
import com.example.skydelivery.exception.AccountNotFoundException;
import com.example.skydelivery.exception.PasswordErrorException;
import com.example.skydelivery.mapper.EmployeeMapper;
import com.example.skydelivery.properties.JwtProperties;
import com.example.skydelivery.service.EmployeeService;
import com.example.skydelivery.utils.JwtUtil;
import com.example.skydelivery.vo.EmployeeLoginVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 员工登录
     * @param employeeLoginDTO 登录DTO
     * @return 登录VO
     */
    public EmployeeLoginVO login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        // 1. 根据用户名查询数据库
        Employee employee = employeeMapper.getByUsername(username);

        // 2. 处理各种异常情况
        // 2.1 账号不存在
        if (employee == null) {
            throw new AccountNotFoundException("账号不存在");
        }

        // 2.2 账号被锁定
        if (employee.getStatus() == StatusConstant.DISABLE) {
            throw new AccountLockedException("账号已被锁定");
        }

        // 2.3 密码错误
        password = DigestUtils.md5DigestAsHex(password.getBytes(StandardCharsets.UTF_8));
        if (!password.equals(employee.getPassword())) {
            throw new PasswordErrorException("密码错误");
        }

        // 3. 登录成功，生成JWT令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put("empId", employee.getId());
        String token = JwtUtil.createJWT(
                JwtUtil.getSecretKey(jwtProperties.getAdminSecretKey()),
                jwtProperties.getAdminTtl(),
                claims
        );

        // 4. 构建返回结果
        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(username)
                .name(employee.getName())
                .token(token)
                .build();

        return employeeLoginVO;
    }
}
