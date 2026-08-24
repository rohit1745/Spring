package com.cfs.jpa_p01.Service;

import com.cfs.jpa_p01.Repo.employeeRepo;
import com.cfs.jpa_p01.entity.employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class employeeServiceImpl implements employeeService {


    @Autowired
    private employeeRepo employeeRepo;


    @Override
    public employee saveEmployee(employee employee) {
        return employeeRepo.save(employee);
    }

    @Override
    public List<employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    @Override
    public employee getEmployeeId(Integer id) {
        return employeeRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Employee is not found"));
    }

    @Override
    public employee updateEmployee(Integer id, employee employee) {
        employee exsitingEmployee = employeeRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Employee is not find id="+id));

        exsitingEmployee.setName(employee.getName());
        exsitingEmployee.setID(employee.getID());
        exsitingEmployee.setEmail(employee.getEmail());
        exsitingEmployee.setSalary(employee.getSalary());
        exsitingEmployee.setDepartment(employee.getDepartment());

        return employeeRepo.save(exsitingEmployee);
    }

    @Override
    public employee deleteEmployee(Integer id) {
        employee exsitingEmployee = employeeRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Employee is not find id="+id));

        employeeRepo.delete(exsitingEmployee);

        return exsitingEmployee;
    }
}
