package com.ss13.service;

import com.ss13.exception.EmployeeNotFoundException;
import com.ss13.model.Employee;
import com.ss13.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void getAllEmployees_ReturnList() {

        List<Employee> employees = List.of(
                new Employee(1L, "Nguyen Van A", "IT", 15000000.0),
                new Employee(2L, "Tran Thi B", "HR", 12000000.0)
        );

        when(repository.findAll()).thenReturn(employees);

        List<Employee> result = employeeService.getAllEmployees();

        assertFalse(result.isEmpty());
        assertEquals(2, result.size());

        verify(repository).findAll();
    }

    @Test
    void getById_Found() {

        Employee employee = new Employee(
                1L,
                "Nguyen Van A",
                "IT",
                15000000.0
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(employee));

        Employee result =
                employeeService.getEmployeeById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Nguyen Van A", result.getFullName());

        verify(repository).findById(1L);
    }

    @Test
    void getById_NotFound_ThrowException() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.getEmployeeById(1L)
        );

        verify(repository).findById(1L);
    }

    @Test
    void addEmployee_Success() {

        Employee employee = new Employee(
                null,
                "Nguyen Van A",
                "IT",
                15000000.0
        );

        Employee saved = new Employee(
                1L,
                "Nguyen Van A",
                "IT",
                15000000.0
        );

        when(repository.save(employee))
                .thenReturn(saved);

        Employee result =
                employeeService.addEmployee(employee);

        assertNotNull(result.getId());
        assertEquals(1L, result.getId());

        verify(repository).save(employee);
    }

    @Test
    void deleteEmployee_RemovesCorrectElement() {

        Employee employee = new Employee(
                1L,
                "Nguyen Van A",
                "IT",
                15000000.0
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(repository).delete(employee);
    }
}
