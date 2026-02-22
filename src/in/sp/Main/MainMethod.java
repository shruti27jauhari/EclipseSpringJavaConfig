package in.sp.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import in.sp.StudentMethos.Student;
import in.sp.resources.SpringConfigFile;

public class MainMethod {
	
	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);
		Student student = (Student)context.getBean(Student.class);
		student.display();
	}
}
