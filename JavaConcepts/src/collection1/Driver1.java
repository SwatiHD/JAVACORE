package collection1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver1 {

	public static void main(String[] args) {
	List<String> list = new ArrayList<String>();
	list.add("Iphone18");
	list.add("Iphone17");
	list.add("Iphone19");
	list.add("Iphone10");
	
	//ITERATING
	
	//for loop
	for(int i=0;i<list.size();i++) {
		System.out.println(list.get(i));
	}

	//for each loop
	System.out.println("for each loop");
	for(String listeach : list) {
		System.out.println(listeach);
	}
	
	// iterator
	System.out.println("iterator loop");
	Iterator<String> itr = list.iterator(); // iterator alwys goes in forward direction
	while(itr.hasNext()) { // check if next element is available or not
		String product = itr.next(); // get the element and moves cursor to next element
		System.out.println(product);
	}
	}

}
