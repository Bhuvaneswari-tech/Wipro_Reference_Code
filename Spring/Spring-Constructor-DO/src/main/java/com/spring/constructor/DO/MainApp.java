package com.spring.constructor.DO;

import org.springframework.core.io.Resource;

/*import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
*/
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.*;

public class MainApp {

	public static void main(String[] args) {
		Resource r=new ClassPathResource("Beans.xml");
		BeanFactory factory=new XmlBeanFactory(r);
		//ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		Employee obj = (Employee)factory.getBean("e");
		obj.show();

	}

}
