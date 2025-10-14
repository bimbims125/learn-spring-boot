package com.learn.learn_spring.utils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
// import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;
// import java.util.List;
// import java.util.ArrayList;

public class Utils {
  public static ResponseEntity<Map<String, Object>> createResponse(Object data, Integer total) {
    Map<String, Object> response = new HashMap<>();
    response.put("data", data);
    response.put("success", true);
    if (total != null) {
      response.put("total", total);
    }
    return ResponseEntity.ok(response);
  }

  public static ResponseEntity<Map<String, Object>> createErrorResponse(String message, HttpStatus status) {
    Map<String, Object> response = new HashMap<>();
    response.put("error", message);
    response.put("success", false);
    return new ResponseEntity<>(response, status);
  }
}
