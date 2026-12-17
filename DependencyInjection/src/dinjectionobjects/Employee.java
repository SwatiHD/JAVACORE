package dinjectionobjects;

public class Employee {
		private String name;
		private int id;
		private double salary;
		private Address address;
		
		public Employee() {
			System.out.println("Employee is created");
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public double getSalary() {
			return salary;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
		public Address getAddress() {
			return address;
		}
		public void setAddress(Address address) {
			System.out.println("address is called");
			this.address = address;
		}
		
		
		
}
