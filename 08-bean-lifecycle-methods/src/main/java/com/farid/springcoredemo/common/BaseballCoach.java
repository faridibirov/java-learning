package com.farid.springcoredemo.common;


@Component
public class BaseballCoach implements Coach {

    public BaseballCoach()
    {
        System.out.println("In constructor: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Spend 30 minutes in batting practice";
    }
}