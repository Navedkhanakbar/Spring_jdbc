package com.example.Sjdbc;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Employee_service {

    @Autowired
    private repo re;


    public List<Employee> findAll() {
        return re.findall();
    }


    public Employee find_by_id(int id) {
        return re.findbyID(id);
    }

    public void new_employee(Employee employee) {
        re.save(employee);
    }

    public void update(Employee employee) {
        re.update(employee);
    }

    public void delete(int id) {
        re.delete(id);
    }


}
