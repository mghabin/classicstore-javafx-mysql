/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classicstore;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 */
public class DBConnector {
    public static Connection getConnection() throws SQLException{
    	// Credentials come from environment variables instead of being hard-coded.
    	String user = System.getenv().getOrDefault("CLASSICSTORE_DB_USER", "root");
    	String password = System.getenv().getOrDefault("CLASSICSTORE_DB_PASSWORD", "");
    	return DriverManager.getConnection("jdbc:mysql://localhost/classicstore?useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=Europe/Moscow", user, password);
    }
    
}
