package collections;

import java.util.ArrayList;
import java.util.List;

import java.util.ListIterator;

public class ListIteratorDemo {
	
	public static void main(String[] args) {
		
		List li=new ArrayList();
		li.add(10);
		li.add("deepak");
		li.add("rahul");
		
		System.out.println(li);
		
//		ListIterator litr=li.listIterator();
//		while(litr.hasNext()) {
//			System.out.println(litr.next());
//		}
		
		System.out.println("-------------------------");
		
		
		
		ListIterator litr=li.listIterator();
		
		while(litr.hasNext()) {
			litr.next();
		}
		
		while(litr.hasPrevious()) {
			System.out.println(litr.previous());
		}
		
		   litr.set(20);
	        // set(20) replaces the last element returned by previous(),
	        // which was 10.
	        // [20, deepak, rahul]

	        litr.next();
	        // next() returns 20 and moves the cursor after 20.
	        // Last returned element = 20
	        // [20|, deepak, rahul]

	        litr.next();
	        // next() returns "deepak" and moves the cursor after deepak.
	        // Last returned element = "deepak"
	        // [20, deepak|, rahul]

	        litr.set(200);
	        // set(200) replaces the last element returned by next(),
	        // which was "deepak".
	        // [20, 200, rahul]

	        
		System.out.println(li);  // [20, deepak, rahul]
		
		li.set(0, 100); // List's method since list is index based
		System.out.println(li); // [100, deepak, rahul]
		
		
	}

}
