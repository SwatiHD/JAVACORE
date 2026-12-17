package dinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class SpringApplication1 {

	public static void main(String[] args) {
		ApplicationContext container = new FileSystemXmlApplicationContext("C:\\Users\\swati\\git\\repositoryspring\\DependencyInjection\\spring.xml");
		
		Object obj1 = container.getBean("product1");
		ProductInformation pr1= (ProductInformation) obj1;
		System.out.println(pr1);
		
		Object obj = container.getBean("product2");
		ProductInformation pr2= (ProductInformation) obj;
		System.out.println(pr2);

	}

}
