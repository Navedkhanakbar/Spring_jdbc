package com.example.Sjdbc;

import com.example.Sjdbc.*;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/employees")
public class Employee_rest_controller {

    @Autowired
    private Employee_service service;

    @GetMapping
    public List<Employee> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Employee findby_id(@PathVariable int id) {
        return service.find_by_id(id);
    }

    @PostMapping
    public String create(@RequestBody Employee employee) {
        service.new_employee(employee);
        return "Employee is added successfully";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable int id,@RequestBody Employee employee) {
        service.update(employee);
        return "this Id has been updated";
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "this is has been deleted";
    }

}
