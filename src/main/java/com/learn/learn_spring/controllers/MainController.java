package com.learn.learn_spring.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
@RequestMapping("/api/v1")
public class MainController {
  @RequestMapping(value="/", method=RequestMethod.GET)
  @ResponseBody
  public String index(){
    return "Hello, World!";
  }

}
