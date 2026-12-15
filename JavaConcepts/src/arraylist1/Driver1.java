package arraylist1;

import java.util.ArrayList;

public class Driver1 {

	public static void main(String[] args) {
		
		//default capacity is 10
		//ArrayList<String> list = new ArrayList(25); //initial capacity will be 25(0-24 index)
		ArrayList<String> list = new ArrayList();
		list.add("Swati");
		list.add("mythili");
		list.add("rekha");
		list.add("praveen");
		list.add("aman");
		//initial capacity is 10,, here the size is 5 since there are 5 elements(0-4--index)
		System.out.println(list);
		

	}

}
