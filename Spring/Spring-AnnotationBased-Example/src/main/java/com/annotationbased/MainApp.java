package com.annotationbased;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		Profile p = (Profile)context.getBean("profile");
		p.printName();
		p.printAge();
		
		Student s = (Student)context.getBean("student2");
		System.out.println(s.getName());
		System.out.println(s.getAge());
	}

}
