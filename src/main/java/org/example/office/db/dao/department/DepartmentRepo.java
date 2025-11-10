package org.example.office.db.dao.department;

import org.example.office.entity.Department;

import java.util.List;

public class DepartmentRepo {

    public void addDepartment(Department d) {
        DepartmentDao.addDepartment(d);
    }

    public void removeDepartment(Department d) {
        DepartmentDao.removeDepartment(d);
    }

    public List<Department> findAllDepartments() {
        return DepartmentDao.findAll();
    }

    public void createDB() {
        createDB();
    }
}
