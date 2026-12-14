package com.farid.springcoredemo.common;


@Component
@Lazy
public class TrackCoach implements Coach {

    public TrackCoach()
    {
        System.out.println("In constructor: " + getClass().getSimpleName());
    }


    @Override
    public String getDailyWorkout() {
        return "Run a hard 5k";
    }
}