package springconcept;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class SpringApplication {

	public static void main(String[] args) {
		ApplicationContext container = new FileSystemXmlApplicationContext("C:\\Users\\swati\\OneDrive\\Desktop\\JAVA\\SPRING\\SpringFW\\spring.xml");
   
		Object obj = container.getBean("address2");
		Address adr = (Address) obj;
		System.out.println(adr.getLocation());
	}

}
