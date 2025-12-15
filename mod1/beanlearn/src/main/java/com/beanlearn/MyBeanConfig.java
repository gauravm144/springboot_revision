package com.beanlearn;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyBeanConfig {

    @Bean
    public MyPOJO myPOJO(){
        return new MyPOJO(10);
    }
}
