package treeset;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {
		Products p1= new Products("iphone", "electronic");
		Products p2= new Products("iphone", "aelectronic");
		Products p3= new Products("samsung", "electronic");
		Products p4= new Products("lg3", "electronic");
		Products p5= new Products("zylo", "electronic");
		Set<Products> set = new TreeSet<Products>();
		
		set.add(p1);
		set.add(p2);
		set.add(p3);
		set.add(p4);
		set.add(p5);
		
		for(Products p: set) {
			System.out.println(p.productName+" "+p.productType );
		}
	}

}
