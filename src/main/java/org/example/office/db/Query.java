package org.example.office.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Query {

    private PreparedStatement statement;

    public Query(PreparedStatement statement) {
        this.statement = statement;
    }

    public Query with(int i, String str) {
        try {
            statement.setString(i, str);
        }
        catch (SQLException e) {e.printStackTrace();}
        return this;
    }

    public Query with(int i, Integer integer) {
        try {
            statement.setInt(i, integer);
        }
        catch (SQLException e) {e.printStackTrace();}
        return this;
    }

    public ResultSet executeQuery() {
        try (ResultSet resultSet = statement.executeQuery()){
            return resultSet;
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void execute() {
        try {
            statement.execute();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
