package hashset;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;

public class HashCollect {

	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
//		ArrayList<String> set = new ArrayList<String>();
//		LinkedList<String> set = new LinkedList<String>();
		
		String element = "SWATI";
		int hash = element.hashCode();
		
		System.out.println(hash);
		//N is default capacity=16
		//Bitwise & operator// hash & N-1--> hash & 15 ---> 4th index imagine
		
		int index = hash & 15; 
		System.out.println(index);
		
		
		// after java 7
		int spreadhash = hash ^(hash>>>16);
		System.out.println(spreadhash);
		int index2= spreadhash & 15;
		System.out.println(index2);
		
		set.add("HYD");
		set.add("DEL");
		set.add("CH");
		set.add("PUN");
		set.add("HYD");
		set.add("BLR");
		
		System.out.println("HashCollect.main()"+ set);

	}

}
