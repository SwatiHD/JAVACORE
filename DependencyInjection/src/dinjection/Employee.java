package dinjection;

public class Employee {
	public String companyName="swati";
	public String emailId="swati@gmail";
	public int empId;
	public String empName;
	
	public Employee() {
		System.out.println("Emp obj is created");
	}
	
	public void printEmployeeInfo() {
		System.out.println(companyName);
		System.out.println(emailId);
		System.out.println(empId);
		System.out.println(empName);
	}
	
	//setters
	public void setEmpId(int empId) {
		System.out.println("Employee.setEmpId() is called");
		this.empId= empId;
	}
	public void setEmpName(String empName) {
		System.out.println("Employee.setEmpName() is called");
		this.empName= empName;
	}
}
