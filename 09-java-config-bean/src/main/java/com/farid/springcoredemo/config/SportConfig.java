package com.farid.springcoredemo.config;

@Configuration
public class SportConfig {

    @Bean("aquatic")
    public Coach swimCoach()
    {
        return new SwimCoach();
    }
}