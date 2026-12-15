package collection1;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver2 {

	public static void main(String[] args) {
		Set<String> set = new HashSet<String>();
		
		set.add("iphone1");
		set.add("iPhone19");
		set.add("iPhone18");
		
		Iterator<String> itr = set.iterator();
		while(itr.hasNext()) {
			String products = itr.next();
			System.out.println(products);
		}

	}

}
