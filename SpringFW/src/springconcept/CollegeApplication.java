package springconcept;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;
public class CollegeApplication {

	public static void main(String[] args) {
		//NORMAL JAVA CODE
//		Address address1 = new Address();
//		 
//		address1.setLocation("Banaglore");
//		address1.setPincode(560072);
//		
//		Student s1= new Student();
//		s1.setName("Swati HD");
//		s1.setMobilenumber(294329141);
//		
//		//Student is having dependency of Address obj means student is dependent on address obj
//		s1.setAddress(address1); // injecting address obj into Student obj
//		
//		
//		System.out.println(s1.getName());
//		System.out.println(s1.getMobilenumber());
//		
//		// getting Address obj of s1
//		Address adr1= s1.getAddress();
//		System.out.println(adr1.getLocation());
//		System.out.println(adr1.getPincode());
		
		
		//SPRING CODE
		
		//Create Container obj and pass the xml file to this container
		
		//pass file path to container
		ApplicationContext container = new FileSystemXmlApplicationContext("C:\\Users\\swati\\OneDrive\\Desktop\\JAVA\\SPRING\\SpringFW\\spring.xml");
		
		//to get address1 obj from Address class give bean Id to container to check if address1 is present in container
		Object obj = container.getBean("address1");
		// the result obj will be enclosed with OBJECT class so typecast it
		Address adr = (Address) obj;
		adr.printMyAddress();
		
		// similarly for Student Class
		Object obj1 = container.getBean("student1");
		Student s1= (Student) obj1;
		System.out.println(s1.getMobilenumber());
		System.out.println(s1.getName());
		
	}

}
