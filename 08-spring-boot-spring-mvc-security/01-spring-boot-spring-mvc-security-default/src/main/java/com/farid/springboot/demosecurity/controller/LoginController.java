package com.farid.springboot.demosecurity.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/showMyLoginPage")
    public String showmyLoginPage() 
    {
        //return "plain-login";
        return "fancy-login";
    }


    
    @GetMapping("/access-denied")
    public String showAccessDeniedPage() 
    {
        //return "plain-login";
        return "access-denied";
    }
 
}