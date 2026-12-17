package annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class SpringAnnotationDemo {

	public static void main(String[] args) {
		ApplicationContext container = new AnnotationConfigApplicationContext(SpringBeansConfiguration.class);

		Student std = (Student) container.getBean("student1");
		System.out.println(std);
		
		Student std2 = (Student) container.getBean("student2");
		System.out.println(std2);
		
		
		College clg = (College) container.getBean("college1");
		System.out.println(clg);
		System.out.println(clg.getCollegeName());
		
		College clg2 = (College) container.getBean("college2");
		System.out.println(clg2);
		System.out.println(clg2.getCollegeName());
		System.out.println(clg2.getCount());
	}

}
