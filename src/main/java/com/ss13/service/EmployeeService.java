package com.ss13.service;
import com.ss13.exception.EmployeeNotFoundException;
import com.ss13.model.Employee;
import com.ss13.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


import java.util.List;

@Slf4j
@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAllEmployees(){
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id){
        return repository.findById(id)
                .orElseThrow(()->{
                    log.warn("Employee not found with id: {}",id);
                    return new EmployeeNotFoundException(
                            "Employee not found with id: "+id
                    );
                });
    }

    public Employee addEmployee(Employee employee){
        try {
            return repository.save(employee);
        }catch(Exception e){
            log.error("Error adding employee",e);
            throw e;
        }
    }

    public Employee updateEmployee(Long id, Employee employee){
        Employee exitsting = getEmployeeById(id);
        exitsting.setFullName(
                employee.getFullName()
        );
        exitsting.setDepartment(
                employee.getDepartment()
        );
        exitsting.setSalary(
                employee.getSalary()
        );
        try{
            return repository.save(exitsting);
        }catch(Exception e){
            log.error("Error updating employee",e);
            throw e;
        }
    }

    public void deleteEmployee(Long id){
        Employee exitsting = getEmployeeById(id);

        try{
            repository.delete(exitsting);
        }catch(Exception e){
            log.error("Error deleting employee",e);
            throw e;
        }
    }
}
