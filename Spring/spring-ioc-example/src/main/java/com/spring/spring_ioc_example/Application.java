package com.spring.spring_ioc_example;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Application {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("resources/applicationContext.xml");
		HelloWorld obj = (HelloWorld) context.getBean("helloWorld");
        obj.getMessage();

	}

}
