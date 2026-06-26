package com.example.skydelivery.mapper;

import com.example.skydelivery.entity.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EmployeeMapper {

    /**
     * 根据用户名查询员工
     * @param username 用户名
     * @return 员工对象
     */
    @Select("SELECT * FROM employee WHERE username = #{username}")
    Employee getByUsername(String username);
}
