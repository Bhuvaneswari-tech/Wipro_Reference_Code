package com.spring.autowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		NonVegPizza obj = (NonVegPizza)context.getBean("a");
		System.out.println(obj.getPizza());

	}

}
