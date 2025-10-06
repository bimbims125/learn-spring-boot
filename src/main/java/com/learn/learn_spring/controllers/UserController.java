package com.learn.learn_spring.controllers;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.learn.learn_spring.models.User;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

@RestController
public class UserController {
  // Method 1: Return Map yang akan otomatis diconvert ke JSON
  @GetMapping("/user")
  public Map<String, Object> index(){
    Map<String, Object> response = new HashMap<>();
    response.put("message", "User Page");
    response.put("status", "success");
    response.put("timestamp", System.currentTimeMillis());
    return response;
  }

  // Method 2: Return object custom
  @GetMapping("/user/{id}")
  public Map<String, Object> show(@PathVariable String id){
    Map<String, Object> user = new HashMap<>();
    user.put("id", id);
    user.put("name", "User " + id);
    user.put("email", "user" + id + "@example.com");
    user.put("status", "active");

    Map<String, Object> response = new HashMap<>();
    response.put("data", user);
    response.put("message", "User found");
    response.put("success", true);

    return response;
  }

  // Method 3: Return List untuk multiple data
  @GetMapping("/users")
  public Map<String, Object> getAllUsers(){
    List<Map<String, Object>> users = new ArrayList<>();

    // Sample data
    for(int i = 1; i <= 3; i++){
      Map<String, Object> user = new HashMap<>();
      user.put("id", i);
      user.put("name", "User " + i);
      user.put("email", "user" + i + "@example.com");
      users.add(user);
    }

    Map<String, Object> response = new HashMap<>();
    response.put("data", users);
    response.put("total", users.size());
    response.put("success", true);

    return response;
  }

  // Method 4: Return User object langsung (akan otomatis jadi JSON)
  @GetMapping("/user/{id}/profile")
  public User getUserProfile(@PathVariable Long id){
    return new User(id, "User " + id, "user" + id + "@example.com", "active");
  }

  // Method 5: Return List User objects
  @GetMapping("/users/list")
  public List<User> getUsersList(){
    List<User> users = new ArrayList<>();
    users.add(new User(1L, "John Doe", "john@example.com", "active"));
    users.add(new User(2L, "Jane Smith", "jane@example.com", "inactive"));
    users.add(new User(3L, "Bob Johnson", "bob@example.com", "active"));

    return users;
  }



}
