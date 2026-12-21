package com.farid.springboot.thymeleafdemo.controller;

@Controller
public class DemoController {


    @GetMapping("/hello")
    public String sayHello(Model theModel) {
        theModel.addAttribute("theDate", java.time.LocalDateTime.now());
        return "helloworld";
    }
}