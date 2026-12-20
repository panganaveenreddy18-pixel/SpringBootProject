package com.example.SpringBootProject.controller;

import com.example.SpringBootProject.entity.Employee;
import com.example.SpringBootProject.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController
{
    private final EmployeeService empser;
    public EmployeeController(EmployeeService empser)
    {
        this.empser=empser;
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee emp)
        {
            return empser.addEmployee(emp);
        }



    @GetMapping("/getAllEmployees")
    public List<Employee> getAllEmployees()
    {
        return empser.getAllEmployees();
    }

    @GetMapping("getEmployeeById/{empId}")
    public Employee getEmployeeById(@PathVariable int empId)
    {
        return empser.getEmployeeById(empId);
    }



    @PutMapping("/{empId}")
    public Employee updateEmployee(@PathVariable int empId, @RequestBody Employee emp)
    {
        return empser.updateEmployee(empId,emp);
    }

    @DeleteMapping("/{empId}")
    public boolean deleteEmployee(@PathVariable int empId) {
        return empser.deleteEmployee(empId);
    }

}
