package org.example.offices.test.mock;

import org.example.office.db.dao.employee.EmployeeRepo;
import org.example.office.entity.Department;
import org.example.office.entity.Employee;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class EmployeeRepoMock extends EmployeeRepo {

    private static List<Employee> employees = new ArrayList<>();

    @Override
    public void addEmployee(Employee e) {
        employees.add(e);
    }

    @Override
    public void removeEmploy(Employee e) {
        employees.remove(e);
    }

    @Override
    public List<Employee> findAllEmployees() {
        return new ArrayList<>(employees);
    }

    @Override
    public ArrayList<Employee> findAllEmployees(Department d) {
        return new ArrayList<>((Collection) employees.stream().filter(employee -> employee.getDepartmentId().equals(d.getDepartmentID())));
    }
}
