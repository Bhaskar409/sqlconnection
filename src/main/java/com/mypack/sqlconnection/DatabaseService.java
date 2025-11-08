//package com.mypack.sqlconnection;
//
//import org.springframework.stereotype.Service;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//import java.util.HashMap;
//
//@Service
//public class DatabaseService {
//
//    private final Connection connection;
//
//    public DatabaseService(Connection connection) {
//        this.connection = connection;
//    }
//
//    // Fetch all records from test table
//    public List<Map<String, Object>> getAllTests() throws SQLException {
//        String sql = "SELECT * FROM test";
//        PreparedStatement stmt = connection.prepareStatement(sql);
//        ResultSet rs = stmt.executeQuery();
//
//        List<Map<String, Object>> list = new ArrayList<>();
//        while (rs.next()) {
//            Map<String, Object> row = new HashMap<>();
//            row.put("id", rs.getInt("id"));
//            row.put("name", rs.getString("name"));
//            list.add(row);
//        }
//        return list;
//    }
//
//    // Add new record to test table
//    public int addTest(int id, String name) throws SQLException {
//        String sql = "INSERT INTO test (id, name) VALUES (?, ?)";
//        PreparedStatement stmt = connection.prepareStatement(sql);
//        stmt.setInt(1, id);
//        stmt.setString(2, name);
//        return stmt.executeUpdate();
//    }
//}


package com.mypack.sqlconnection;

import org.springframework.stereotype.Service;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DatabaseService {

    private final Connection connection;

    public DatabaseService(Connection connection) {
        this.connection = connection;
    }

    // Fetch all records
    public List<Map<String, Object>> getAllTests() {
        List<Map<String, Object>> list = new ArrayList<>();
        String query = "SELECT * FROM test";
        try (PreparedStatement stmt = connection.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("id", rs.getInt("id"));
                row.put("name", rs.getString("name"));
                list.add(row);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching data: " + e.getMessage());
        }
        return list;
    }

    // Add a new record
    public void addTest(int id, String name) {
        String query = "INSERT INTO test (id, name) VALUES (?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            stmt.setString(2, name);
            int rows = stmt.executeUpdate();
            System.out.println("Inserted " + rows + " row(s) with id=" + id + " name=" + name);
        } catch (SQLException e) {
            System.err.println("Error inserting data: " + e.getMessage());
        }
    }
}
