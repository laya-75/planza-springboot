package com.planza.events;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "com.planza")

@SpringBootApplication
public class PlanzaEventsApplication {

	public static void main(String[] args) {
		SpringApplication.run(PlanzaEventsApplication.class, args);
	}

}
