package com.farid.springboot.demosecurity.controller;


@Controller
public class DemoController {

    @GetMapping("/")
    public String showHome() 
    {
        return "home";
    }



}