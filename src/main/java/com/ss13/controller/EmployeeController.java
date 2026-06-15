package com.ss13.controller;

import com.ss13.exception.EmployeeNotFoundException;
import com.ss13.model.Employee;
import com.ss13.service.EmployeeService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        logger.info("GET /api/employees called");

        return ResponseEntity.ok(
                employeeService.getAllEmployees()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable Long id) {

        logger.info(
                "GET /api/employees/{} called",
                id
        );

        try {

            return ResponseEntity.ok(
                    employeeService.getEmployeeById(id)
            );

        } catch (EmployeeNotFoundException e) {

            return ResponseEntity.notFound().build();
        }
    }

    // POST
    @PostMapping
    public ResponseEntity<Employee> addEmployee(
            @Valid @RequestBody Employee employee) {

        logger.info("POST /api/employees called");

        try {

            Employee saved =
                    employeeService.addEmployee(employee);

            return ResponseEntity.status(
                    HttpStatus.CREATED
            ).body(saved);

        } catch (Exception e) {

            logger.error(
                    "Error creating employee",
                    e
            );

            return ResponseEntity.badRequest().build();
        }
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {

        logger.info(
                "PUT /api/employees/{} called",
                id
        );

        try {

            Employee updated =
                    employeeService.updateEmployee(
                            id,
                            employee
                    );

            return ResponseEntity.ok(updated);

        } catch (EmployeeNotFoundException e) {

            return ResponseEntity.notFound().build();

        } catch (Exception e) {

            logger.error(
                    "Error updating employee",
                    e
            );

            return ResponseEntity.badRequest().build();
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id) {

        logger.info(
                "DELETE /api/employees/{} called",
                id
        );

        try {

            employeeService.deleteEmployee(id);

            return ResponseEntity.noContent().build();

        } catch (EmployeeNotFoundException e) {

            return ResponseEntity.notFound().build();
        }
    }
}
