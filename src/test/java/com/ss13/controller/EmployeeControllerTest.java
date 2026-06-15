package com.ss13.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ss13.exception.EmployeeNotFoundException;
import com.ss13.model.Employee;
import com.ss13.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.boot.test.mock.mockito.MockBean;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllEmployees_Return200() throws Exception {

        List<Employee> employees = List.of(
                new Employee(1L, "Nguyen Van A", "IT", 15000000.0),
                new Employee(2L, "Tran Thi B", "HR", 12000000.0)
        );

        when(employeeService.getAllEmployees())
                .thenReturn(employees);

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].fullName")
                        .value("Nguyen Van A"));
    }

    @Test
    void getEmployeeById_Found_Return200() throws Exception {

        Employee employee = new Employee(
                1L,
                "Nguyen Van A",
                "IT",
                15000000.0
        );

        when(employeeService.getEmployeeById(1L))
                .thenReturn(employee);

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName")
                        .value("Nguyen Van A"));
    }

    @Test
    void getEmployeeById_NotFound_Return404() throws Exception {

        when(employeeService.getEmployeeById(1L))
                .thenThrow(new EmployeeNotFoundException(
                        "Employee not found"
                ));

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void addEmployee_Return201() throws Exception {

        Employee request = new Employee(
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

        when(employeeService.addEmployee(request))
                .thenReturn(saved);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName")
                        .value("Nguyen Van A"));
    }
}
