package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {

    private static final String URL = "jdbc:mysql://localhost:3306/EmployeeDB?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root"; // ton utilisateur MySQL
    private static final String PASSWORD = "BIATbiat2001---"; // ton mot de passe MySQL

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}