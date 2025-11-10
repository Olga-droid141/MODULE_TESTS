package org.example.office.db.dao;

import org.example.office.db.Sql;

public class _BaseDao {

    public static void createDB() {
        StringBuilder builder = new StringBuilder();
            builder.append("DROP TABLE Department IF EXISTS");
            builder.append("CREATE TABLE Department(ID INT PRIMARY KEY, NAME VARCHAR(255))");
            builder.append("INSERT INTO Department VALUES(1,'Accounting')");
            builder.append("INSERT INTO Department VALUES(2,'IT')");
            builder.append("INSERT INTO Department VALUES(3,'HR')");

            builder.append("DROP TABLE Employee IF EXISTS");
            builder.append("CREATE TABLE Employee(ID INT PRIMARY KEY, NAME VARCHAR(255), DepartmentID INT)");
            builder.append("INSERT INTO Employee VALUES(1,'Pete',1)");
            builder.append("INSERT INTO Employee VALUES(2,'Ann',1)");

            builder.append("INSERT INTO Employee VALUES(3,'Liz',2)");
            builder.append("INSERT INTO Employee VALUES(4,'Tom',2)");

            builder.append("INSERT INTO Employee VALUES(5,'Todd',3)");
            Sql.createQuery(builder.toString()).execute();
    }
}
