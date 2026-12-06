package collections;
import java.util.LinkedList;


public class LinkedListDemo {

	public static void main(String[] args) {
		
		LinkedList ll=new LinkedList();
		ll.add("apple");
		ll.add(0,"mango");
		ll.add(10);
		ll.add(123.4);
		System.out.println(ll); //[apple, mango, 10, 123.4]
		
		ll.addFirst("aaa");
		System.out.println(ll);
		
		ll.removeFirst();
		System.out.println(ll);
		
	}
	
}
