package in.nb.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.nb.beans.Student;
import in.nb.resourses.ConFugFile;

public class Main {

	public static void main(String[] args)  
	 {
       
		ApplicationContext context = new AnnotationConfigApplicationContext(ConFugFile.class);
		
		Student std=context.getBean(Student.class);
		std.display();

	}

}
