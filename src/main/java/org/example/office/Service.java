package org.example.office;

import org.example.office.db.dao.department.DepartmentRepo;
import org.example.office.db.dao.employee.EmployeeRepo;
import org.example.office.entity.Department;
import org.example.office.entity.Employee;

import java.util.List;

public class Service {

    private DepartmentRepo departmentRepo;
    private EmployeeRepo employeeRepo;

    public Service(DepartmentRepo departmentRepo, EmployeeRepo employeeRepo) {
        this.departmentRepo = new DepartmentRepo();
        this.employeeRepo = new EmployeeRepo();
    }


    public void createDB() {
        departmentRepo.createDB();//не хотела для этого отедельный класс писать
    }

    public void addDepartment(Department d) {
        departmentRepo.addDepartment(d);
    }

    public void removeDepartment(Department d) {
        departmentRepo.removeDepartment(d);
        employeeRepo.findAllEmployees(d).forEach(e -> employeeRepo.removeEmploy(e));
    }

    public void addEmployee(Employee empl) {
        employeeRepo.addEmployee(empl);
    }

    public void removeEmployee(Employee empl) {
        employeeRepo.removeEmploy(empl);
    }

    public List<Department> getAllDepartments() {
        return departmentRepo.findAllDepartments();
    }

    public List<Employee> getAllEmployee() {
        return employeeRepo.findAllEmployees();
    }
}
