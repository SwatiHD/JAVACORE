package dinjectionobjects;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class SpringDJObjects {

	public static void main(String[] args) {
ApplicationContext container = new FileSystemXmlApplicationContext("C:\\Users\\swati\\git\\repositoryspring\\DependencyInjection\\spring-inj-obj.xml");
		
		Employee empobj =(Employee) container.getBean("employee");
		System.out.println(empobj.getId());
		System.out.println(empobj.getName());
		System.out.println(empobj.getSalary());
		Address emponeaddr = empobj.getAddress();
		System.out.println("employee address :"+emponeaddr.getCity());
		
		Address adr1 = (Address) container.getBean("office");
		System.out.println("address address :"+adr1.getCity());
		
		
	}

}
