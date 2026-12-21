package com.farid.springboot.thymeleafdemo.controller;

@Controller
public class HelloWorldController {


    @RequestMapping("/showForm")
    public String showForm() {
        return "helloworld-form";
    }

    @RequestMapping("/processForm")
    public String processForm() {
        return "helloworld";
    }

    @RequestMapping("/processFormV2")
    public String letsShoutDude(HttpServletRequest request, Model model) {
        String theName = request.getParameter("studentName");
        theName = theName.toUpperCase();
        String result = "Yo! " + theName;
        model.addAttribute("message", result)
        return "helloWorld";
    }

    @RequestMapping("/processFormV3")
    public String processFormV3(@ReuquestParam("studentName") String theName, Model model) {
        theName = theName.toUpperCase();
        String result = "Hey My Friend from v3! " + theName;
        model.addAttribute("message", result)
        return "helloWorld";
    }
}