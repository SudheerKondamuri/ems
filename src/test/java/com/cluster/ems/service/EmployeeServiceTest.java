package com.cluster.ems.service;

import com.cluster.ems.dto.EmployeeDto;
import com.cluster.ems.entity.Employee;
import com.cluster.ems.mapper.EmployeeMapper;
import com.cluster.ems.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    // Use real instance, not mock
    private final EmployeeMapper employeeMapper = new EmployeeMapper();

//    private Employee employee;
//    private EmployeeDto dto;


    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        employeeService = new EmployeeService(employeeRepository, employeeMapper);
    }

    @Test
    void testCreateEmployee() {

        EmployeeDto dto = new EmployeeDto();
//        dto.setId(1L);
        dto.setFirstName("Prasanna");
        dto.setLastName("Kumar");
        dto.setEmail("prasanna@adp.com");

        Employee employee = employeeMapper.toEntity(dto);
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        EmployeeDto result = employeeService.createEmployee(dto);

        assertNotNull(result);
        assertEquals("John", result.getFirstName());

        // Arrange — define how mocks should behave
//        when(employeeMapper.toEntity(dto)).thenReturn(employee);
//        when(employeeRepository.save(employee)).thenReturn(employee);
//        when(employeeMapper.toDTO(employee)).thenReturn(dto);
//
//        // Act — call the method
//        EmployeeDto result = employeeService.createEmployee(dto);
//
//        // Assert — verify results
//        assertNotNull(result);
//        assertEquals("Prasanna", result.getFirstName());
//        assertEquals("prasanna@adp.com", result.getEmail());

        // Verify interactions (Mockito check)
        verify(employeeRepository, times(1)).save(employee);
    }

}

