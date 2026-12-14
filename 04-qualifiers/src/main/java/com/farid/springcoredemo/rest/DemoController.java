package com.farid.springcoredemo.rest;

@RestController
public class DemoController  {

    private Coach myCoach;

    @Autowired
    public DemoController(@Qualifier("baseballCoach")Coach theCoach) {
        myCoach = theCoach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout()
    {
        return myCoach.getDailyWorkout();
    }
}

