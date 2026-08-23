package com.cfs.jpa_p01.Service;

import com.cfs.jpa_p01.Repo.employeeRepo;
import com.cfs.jpa_p01.entity.employee;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface employeeServiceImpl extends employeeService {


    @Autowired
    private employeeRepo employeeRepo;


    @Override
    default employee saveEmployee(employee employee) {
        return employeeRepo.save(employee);
    }

    @Override
    default List<employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    @Override
    default employee getEmployeeId(Integer id) {
        return employeeRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Employee is not found"));
    }

    @Override
    default employee updateEmployee(Integer id, employee employee) {
        employee exsitingEmployee = employeeRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Employee is not find id="+id));

        exsitingEmployee.setName(employee.getName());
    }

    @Override
    default void deleteEmployee(Integer id) {

    }
}
