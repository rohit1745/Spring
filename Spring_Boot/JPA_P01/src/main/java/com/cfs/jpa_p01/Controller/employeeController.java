package com.cfs.jpa_p01.Controller;

import com.cfs.jpa_p01.Service.employeeService;
import com.cfs.jpa_p01.entity.employee;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employe")
public class employeeController {

    private employeeService employeeService;

    public employee saveEmployee(@RequestBody employee employee)
    {
        return employeeService.saveEmployee(employee);
    }

    @GetMapping
    public List<employee> getAllEmployees()
    {
        return employeeService.getAllEmployees();
    }


    @GetMapping("/{id}")
    public employee getEmployeeId(@PathVariable Integer Id)
    {
        return employeeService.getEmployeeId(Id);
    }

    @PutMapping
    public employee updateEmployee(@PathVariable Integer id , @RequestBody employee employee)
    {
        return employeeService.updateEmployee(id,employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id)
    {

        employeeService.deleteEmployee(id);
        return "Employeem deleted Successfully........";
    }
}

