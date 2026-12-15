package DeepCopy;


public class Driver {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address adr= new Address("1st main", "2nd Cross", "Bangalore");
		Employee emp = new Employee("Swati", "2345", adr);
		Employee clonedemp = (Employee) emp.clone();
		
		clonedemp.address.city = "Hyd";
		System.out.println("Driver.main()"+ emp.address.city);
		System.out.println("Driver.main2()"+clonedemp.address.city); // nested obj doesnot change cz they have separate reference
		
		clonedemp.name="hari";
		System.out.println("Driver.main()"+ emp.name);
		System.out.println("Driver.main2()"+clonedemp.name);// level -1 obj also shared different reference

	}

}
