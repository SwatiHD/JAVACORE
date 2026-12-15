package dinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;
public class SpringApplication {

	public static void main(String[] args) {
		ApplicationContext container = new FileSystemXmlApplicationContext("C:\\Users\\swati\\OneDrive\\Desktop\\JAVA\\SPRING\\DependencyInjection\\spring.xml");
		Object obj = container.getBean("e1");
		Employee emp1= (Employee) obj;
		emp1.printEmployeeInfo();
	}
 
}
