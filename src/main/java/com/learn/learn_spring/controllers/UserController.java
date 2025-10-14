package com.learn.learn_spring.controllers;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
// import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import org.springframework.web.bind.annotation.RequestMapping;

// Importing utility methods
import static com.learn.learn_spring.utils.Utils.createResponse;
import static com.learn.learn_spring.utils.Utils.createErrorResponse;

import org.springframework.http.HttpStatus;



@RestController
@RequestMapping("/api/v1/users")
public class UserController {

  // GET ALL USERS
  @GetMapping()
  public ResponseEntity<Map<String, Object>> getAllUsers() {
    List<Map<String, Object>> users = generateUsers(3);
    return createResponse(users, users.size());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Map<String, Object>> getUserById(@PathVariable Long id) {
    try{
      if(id <= 0) {
        return createErrorResponse("Invalid user ID", HttpStatus.BAD_REQUEST);
      }
      // Simulate a scenario where users with ID > 10 do not exist
      if (id > 10) {
        return createErrorResponse("User not found with ID: " + id, HttpStatus.NOT_FOUND);
      }
      Map<String, Object> user = createUser(id);
      return createResponse(user, null);
    }catch(Exception e){
      return createErrorResponse("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  // Helper method to generate a list of users
  private List<Map<String, Object>> generateUsers(int count) {
    List<Map<String, Object>> users = new ArrayList<>();
    for(int i = 1; i <= count; i++) {
      users.add(createUser((long)i));
    }
    return users;
  }

  // Helper method to create a single user
  private Map<String, Object> createUser(Long id) {
    Map<String, Object> user = new HashMap<>();
    user.put("id", id);
    user.put("name", "User " + id);
    user.put("email", "user" + id + "@example.com");
    user.put("status", "active");
    return user;
  }


}
