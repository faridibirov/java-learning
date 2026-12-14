package com.farid.springcoredemo.common;


@Component
public class TennisCoach implements Coach {


    public TennisCoach()
    {
        System.out.println("In constructor: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Practice your backhand volley";
    }
}