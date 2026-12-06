package collections;
import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListDemo2 {
	
	public static void main(String[] args) {
		
		ArrayList al=new ArrayList();
		al.add(100);
		al.add(200);
		al.add(300);
		
		LinkedList ll=new LinkedList(al);
		System.out.println(ll);  //[100, 200, 300]
	
		
		
	}

}
