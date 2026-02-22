package in.sp.resources;
import in.sp.StudentMethos.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfigFile {		
		
		@Bean
		public Student student() {
			Student student = new Student();
			student.setName("John Doe");
			student.setRollNo(123);
			student.setCourse("Computer Science");
			return student;
	}

}
