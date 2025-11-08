//package com.mypack.sqlconnection;
//
//import org.springframework.web.bind.annotation.*;
//
//import java.sql.SQLException;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/test")
//public class DatabaseController {
//
//    private final DatabaseService databaseService;
//
//    public DatabaseController(DatabaseService databaseService) {
//        this.databaseService = databaseService;
//    }
//
//    // GET all records
//    @GetMapping("/all")
//    public List<Map<String, Object>> getAllTests() throws SQLException {
//        return databaseService.getAllTests();
//    }
//
//    // POST new record
//    @PostMapping("/add")
//    public String addTest(@RequestParam int id, @RequestParam String name) throws SQLException {
//        int result = databaseService.addTest(id, name);
//        return result > 0 ? "Record added successfully!" : "Failed to add record.";
//    }
//}



package com.mypack.sqlconnection;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/test")
@CrossOrigin(origins = "*") // Enable CORS globally for this controller
public class DatabaseController {

    private final DatabaseService databaseService;

    public DatabaseController(DatabaseService databaseService) {
        this.databaseService = databaseService;
    }

    // GET all records
    @GetMapping("/all")
    public List<Map<String, Object>> getAllTests() {
        return databaseService.getAllTests();
    }

    // POST new record
    @PostMapping("/add")
    public List<Map<String, Object>> addTest(@RequestParam int id, @RequestParam String name) {
        databaseService.addTest(id, name);
        // Return updated list
        return databaseService.getAllTests();
    }
}
