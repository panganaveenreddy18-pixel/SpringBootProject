package com.example.SpringBootProject.service;

import com.example.SpringBootProject.entity.Employee;
import com.example.SpringBootProject.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService
{
    private final EmployeeRepository empres;
    public EmployeeService(EmployeeRepository empres)
    {
        this.empres=empres;
    }

    public Employee addEmployee(Employee emp)
    {
       return empres.save(emp);
    }

    public List<Employee> getAllEmployees()
    {
        return empres.findAll();
    }

    public Employee getEmployeeById(int empId)
    {
        return empres.findById(empId).orElse(null);
    }

    public Employee updateEmployee(int empId, Employee emp)
    {
        Employee existingEmp = empres.findById(empId).orElse(null);

        if(existingEmp != null)
        {
            existingEmp.setEmpName(emp.getEmpName());
            existingEmp.setDept(emp.getDept());

            return empres.save(existingEmp);
        }

        return null;
    }

    public boolean deleteEmployee(int empId)
    {
        if(empres.existsById(empId)) {
            empres.deleteById(empId);
            return true;
        }
        return false;
    }


}