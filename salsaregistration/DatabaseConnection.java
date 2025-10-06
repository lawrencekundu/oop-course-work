
package com.mycompany.salsaregistration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ezra
 */
class DatabaseConnection {
    private static final String URL = "jdbc:ucanaccess:///Users/ezra/NetBeansProjects/VUE_Exhibition.accdb"; // full path required
    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(URL);
        }
        return conn;
    }
    
}
