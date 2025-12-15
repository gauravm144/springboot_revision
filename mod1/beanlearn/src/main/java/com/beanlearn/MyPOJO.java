package com.beanlearn;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class MyPOJO {
    private int n;
    public MyPOJO(int n) {
        this.n=n;
    }

    public void getHello(){
        System.out.println("Hello");
    }

    @PostConstruct
    public void afterCreation(){
        System.out.println("bean constructed");
    }

    @PreDestroy
    public void beforeDestroy(){
        System.out.println("bean will destroy");
    }

}
