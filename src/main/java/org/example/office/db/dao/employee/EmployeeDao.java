package org.example.office.db.dao.employee;

import org.example.office.db.Sql;
import org.example.office.db.dao._BaseDao;
import org.example.office.entity.Department;
import org.example.office.entity.Employee;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EmployeeDao extends _BaseDao {

    public static void addEmployee(Employee e) {
        final String query = "INSERT INTO Employee VALUES(?,?,?)";
        Sql.createQuery(query).with(0, e.getEmployeeId())
                .with(1, e.getName())
                .with(2, e.getDepartmentId())
                .execute();
    }

    public static void removeEmployee(Employee e) {
        final String query = "DELETE FROM Employee WHERE ID=?";
        Sql.createQuery(query).with(0,e.getEmployeeId()).execute();
    }

    public static List<Employee> findAll() {
        final String query = "SELECT * FROM Employee";
        ResultSet resultSet = Objects.requireNonNull(Sql.createQuery(query)).executeQuery();
        List<Employee> employees = new ArrayList<>();
        try {
            while (resultSet.next()) {
                employees.add(new Employee(resultSet.getInt("ID"),
                        resultSet.getString("NAME"),
                        resultSet.getInt("DepartmentID")));
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
        return employees;
    }

    public static List<Employee> findAll(Department d) {
        final String query = "SELECT * FROM Employee WHERE DepartmentID = ?";
        ResultSet resultSet = Objects.requireNonNull(Sql.createQuery(query).with(0,d.getDepartmentID())).executeQuery();
        List<Employee> employees = new ArrayList<>();
        try {
            while (resultSet.next()) {
                employees.add(new Employee(resultSet.getInt("ID"),
                        resultSet.getString("NAME"),
                        resultSet.getInt("DepartmentID")));
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
        return employees;
    }
}
