package org.example.office.db.dao.employee;

import org.example.office.entity.Employee;

import java.util.List;

public class EmployeeRepo {

    public void addEmployee(Employee e) {
        EmployeeDao.addEmployee(e);
    }

    public void removeEmploy(Employee e) {
        EmployeeDao.removeEmployee(e);
    }

    public List<Employee> findAllEmployees() {
        return EmployeeDao.findAll();
    }
}
