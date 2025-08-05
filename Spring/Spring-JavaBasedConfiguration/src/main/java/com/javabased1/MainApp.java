package com.javabased1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext("ApplicationConfiguration.class");
		Country obj = (Country)context.getBean("countryObj");
		System.out.println(obj.getCountryName());

	}

}
