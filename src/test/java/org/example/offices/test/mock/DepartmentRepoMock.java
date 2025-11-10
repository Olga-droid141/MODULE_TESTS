package org.example.offices.test.mock;

import org.example.office.db.dao.department.DepartmentRepo;
import org.example.office.entity.Department;

import java.util.ArrayList;
import java.util.List;

public class DepartmentRepoMock extends DepartmentRepo {

    private static List<Department> departments = new ArrayList<>();
    private static EmployeeRepoMock employeeRepoMock = new EmployeeRepoMock();

    @Override
    public void addDepartment(Department d) {
        departments.add(d);
    }

    @Override
    public void removeDepartment(Department d) {
        departments.remove(d);
    }

    @Override
    public List<Department> findAllDepartments() {
        return new ArrayList<>(departments);
    }

    @Override
    public void createDB() {

    }
}
