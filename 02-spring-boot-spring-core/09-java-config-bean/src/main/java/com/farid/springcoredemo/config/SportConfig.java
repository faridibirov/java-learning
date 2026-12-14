package com.farid.springcoredemo.config;

import com.farid.springcoredemo.common.Coach;
import com.farid.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("aquatic")
    public Coach swimCoach()
    {
        return new SwimCoach();
    }
}