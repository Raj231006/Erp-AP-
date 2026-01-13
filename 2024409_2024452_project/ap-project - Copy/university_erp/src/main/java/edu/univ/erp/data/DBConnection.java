package edu.univ.erp.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centralized DB connection provider for both auth_db and erp_db.
 * Fits new architecture under: edu.univ.erp.data
 */
public class DBConnection {

    private static final String AUTH_DB_URL = "jdbc:mysql://localhost:3306/auth_db";
    private static final String ERP_DB_URL  = "jdbc:mysql://localhost:3306/erp_db";

    private static final String USER = "root"; 
    private static final String PASSWORD = "root"; 

    // ---------------------- AUTH DB ----------------------
    public static Connection getAuthDbConnection() throws SQLException {
        return DriverManager.getConnection(AUTH_DB_URL, USER, PASSWORD);
    }

    // ---------------------- ERP DB -----------------------
    public static Connection getErpDbConnection() throws SQLException {
        return DriverManager.getConnection(ERP_DB_URL, USER, PASSWORD);
    }
}

