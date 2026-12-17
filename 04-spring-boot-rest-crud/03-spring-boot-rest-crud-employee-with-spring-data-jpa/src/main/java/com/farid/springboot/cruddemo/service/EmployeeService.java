package com.farid.springboot.cruddemo.service;

public interface EmployeeService {

    List<Employee> findAll();
    
    Employee findById(int theId);

    Employee save(Employee theEmployee);

    void deleteById(int theId);
}