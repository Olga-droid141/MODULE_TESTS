package org.example.office.db.dao.department;

import org.example.office.db.Sql;
import org.example.office.db.dao._BaseDao;
import org.example.office.entity.Department;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DepartmentDao extends _BaseDao {

    public static void addDepartment(Department d) {
        final String query = "INSERT INTO Department VALUES(?,?)";
        Sql.createQuery(query).with(0, d.getDepartmentID())
                .with(2, d.getName())
                .execute();
    }

    public static void removeDepartment(Department d) {
        final String query = "DELETE FROM Department WHERE ID=?";
        Sql.createQuery(query).with(0,d.getDepartmentID()).execute();

    }

    public static List<Department> findAll() {
        final String query = "SELECT * FROM Department";
        ResultSet resultSet = Objects.requireNonNull(Sql.createQuery(query)).executeQuery();
        List<Department> departments = new ArrayList<>();
        try {
            while (resultSet.next()) {
                departments.add(new Department(resultSet.getInt("ID"),
                        resultSet.getString("NAME")));
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
        return departments;
    }
}
