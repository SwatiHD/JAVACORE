package autowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class SpringBeanAutoWiring {

	public static void main(String[] args) {
		ApplicationContext container = new FileSystemXmlApplicationContext("C:\\Users\\swati\\git\\repositoryspring\\DependencyInjection\\autospring.xml");
		
		Cart c1 =(Cart) container.getBean("cart");
		Product p1= c1.getProduct();
		System.out.println(p1);
		System.out.println(p1.getProductId());
		System.out.println(p1.getPrice());
		System.out.println(p1.getProductName());

	}

}
