package com.spring.JDBCTemplate;
import org.springframework.context.ApplicationContext;  
import org.springframework.context.support.ClassPathXmlApplicationContext; 
import java.util.*;

public class Test {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		StudentDAO dao = (StudentDAO)context.getBean("jdbc");
		
		int status = dao.saveStudent(new Student(2,"Amit",76));
		System.out.println("Status = "+status);
		
		/*int status=dao.updateStudent(new Student(2,"Bhuvana",97)); 
	    System.out.println(status); */
	    
	   /* Student s=new Student(); 
	    s.setId(2); 
	    int status=dao.deleteStudent(s); 
	    System.out.println(status); */
	    
	    System.out.println("------Listing Multiple Records--------" );
	      List<Student> students = dao.listStudents();
	      
	      for (Student record : students) {
	         System.out.print("ID : " + record.getId() );
	         System.out.print(", Name : " + record.getName() );
	         System.out.println(", Mark : " + record.getMark());
	      }
	}

}
