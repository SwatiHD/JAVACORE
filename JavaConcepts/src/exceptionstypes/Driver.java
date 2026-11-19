package exceptionstypes;

import java.io.ObjectOutputStream;

public class Driver {

	public static void main(String[] args) {
		//String name= null;
		//name.length();
		 String className= "exceptionstypes.Driver";
		 try {
			 ObjectOutputStream oos= new ObjectOutputStream(new FileOutputStream);
			 Class.forName(className);
			 System.out.println("class loaded");
		 }catch(ClassNotFoundException e) {
			 System.out.println("class not found");
			 e.printStackTrace();
		 }

	}

}
