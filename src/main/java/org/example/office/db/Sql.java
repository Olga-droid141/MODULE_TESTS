package org.example.office.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Sql {

    public static Query createQuery(String query) {
        try (Connection con = DriverManager.getConnection("jdbc:h2:.\\Office")) {
            return new Query(con.prepareStatement(query));
        }
        catch (SQLException e) {e.printStackTrace();}
        return null;
    }
}
