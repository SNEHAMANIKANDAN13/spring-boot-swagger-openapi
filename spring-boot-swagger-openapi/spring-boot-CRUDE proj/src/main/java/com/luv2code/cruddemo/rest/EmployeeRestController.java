package com.luv2code.cruddemo.rest;

import com.luv2code.cruddemo.DAO.EmployeeDAO;
import com.luv2code.cruddemo.Service.EmployeeService;
import com.luv2code.cruddemo.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;



@RestController
@RequestMapping("/api")
public class EmployeeRestController {
   /* private EmployeeDAO employeeDAO;
    //quick injection of employeeDAO

    //expose "/employee and return list of employees
    public EmployeeRestController(EmployeeDAO theemployeeDAO) {
        employeeDAO = theemployeeDAO;
    }
        @GetMapping("/employees")
         public List<Employee> findAll() {
            return employeeDAO.findAll();
        }
    } */ //before without using service

    private EmployeeService employeeService;
    private JsonMapper jsonMapper;

    @Autowired
    public EmployeeRestController(EmployeeService theEmployeeService, JsonMapper theJsonMapper) {
        employeeService = theEmployeeService;
        jsonMapper = theJsonMapper;
    }

    @GetMapping("/employees")
    public List<Employee> findAll() {
        return employeeService.findAll();
    }

    //add mapping for GET/employee/{employee id}
    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId) {
        Employee theEmployee = employeeService.findById(employeeId);
        if (theEmployee == null) {
            throw new RuntimeException("Employee is not found-" + employeeId);
        }
        return theEmployee;
    }

    //add new employee POST
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee theEmployee) {
        //also just in case they pass an id in JSON .....set id to 0
        //this is to force a save of new item........instead of update
        theEmployee.setId(0);
        Employee dbEmployee = employeeService.save(theEmployee);
        return dbEmployee;
    }

    //add mapping for PUT/employees-update existing employee
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee) {
        Employee dbEmployee = employeeService.save(theEmployee);
        return dbEmployee;
    }

    //add mapping for patch
    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(@PathVariable int employeeId, @RequestBody Map<String, Object> patchpayload) {
        Employee tempEmployee = employeeService.findById(employeeId);
        //throw exception if null
        if (tempEmployee == null) {
            throw new RuntimeException("Employee id not found-" + employeeId);
        }
        //throw exception if request body contains "id" key
        if (patchpayload.containsKey("id")) {
            throw new RuntimeException("Employee id not allowed in request body- " + employeeId);
        }
        Employee patchedEmployee = jsonMapper.updateValue(tempEmployee, patchpayload);
        Employee dbEmployee = employeeService.save(patchedEmployee);
        return dbEmployee;
    }

    //add mapping for delete /employee/{employeeId}
    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId) {
        Employee tempEmployee = employeeService.findById(employeeId);
        //throw exception if null
        if (tempEmployee == null) {
            throw new RuntimeException("Employee not found- " + employeeId);
        }
        employeeService.deleteById(employeeId);
        return "Deleted employee id-"+employeeId;
    }
}