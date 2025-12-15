package com.beanlearn;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BeanlearnApplication implements CommandLineRunner{

	@Autowired
	MyPOJO myPOJO;

	public static void main(final String[] args) {
		SpringApplication.run(BeanlearnApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		myPOJO.getHello();
		
	}
	

}
