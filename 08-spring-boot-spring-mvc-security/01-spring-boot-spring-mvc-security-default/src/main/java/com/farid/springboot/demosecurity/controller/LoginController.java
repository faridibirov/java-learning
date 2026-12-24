package com.farid.springboot.demosecurity.controller;


@Controller
public class LoginController {

    @GetMapping("/showMyLoginPage")
    public String showmyLoginPage() 
    {
        return "plain-login";
    }

    

}