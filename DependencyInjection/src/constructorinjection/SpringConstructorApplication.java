package constructorinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class SpringConstructorApplication {

	public static void main(String[] args) {
		ApplicationContext container = new FileSystemXmlApplicationContext("C:\\Users\\swati\\git\\repositoryspring\\DependencyInjection\\spiring-const.xml");
		
		CartItems  cartitems= (CartItems) container.getBean("cart2");
		System.out.println(cartitems.getName());
		System.out.println(cartitems.getItemNames());

	}

}
