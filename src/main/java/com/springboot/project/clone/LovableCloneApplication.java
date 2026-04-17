package com.springboot.project.clone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LovableCloneApplication {

	public static void main(String[] args) {
		System.out.println("JVM TimeZone = " + java.util.TimeZone.getDefault().getID());
		SpringApplication.run(LovableCloneApplication.class, args);
	}

}
