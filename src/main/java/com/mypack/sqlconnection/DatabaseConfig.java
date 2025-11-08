//package com.mypack.sqlconnection;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//
//@Configuration
//public class DatabaseConfig {
//
//    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=sqlconn;encrypt=false;";
//    private static final String USER = "sa";
//    private static final String PASSWORD = "1234";
//
//    @Bean
//    public Connection connection() throws SQLException {
//        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
//        conn.setAutoCommit(true); // ensures inserts/updates commit automatically
//        return conn;
//    }
//}
//
//



package com.mypack.sqlconnection;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Configuration
public class DatabaseConfig {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=sqlconn;encrypt=false;";
    private static final String USER = "sa";
    private static final String PASSWORD = "1234";

    @Bean
    public Connection connection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
