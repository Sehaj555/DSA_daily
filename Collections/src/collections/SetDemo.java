package collections;
import java.util.Set;
import java.util.HashSet;
import java.util.Iterator;

public class SetDemo {

	public static void main(String[] args) {
		
		Set s1=new HashSet();
		
		// set is not an index based data structure
		s1.add(10);
		s1.add(20);
		s1.add(30);
		s1.add(10);
		s1.add(100);
		
		System.out.println(s1); // insertion order not followed
		// [20, 100, 10, 30] duplicates not allowed
		
		System.out.println("-------------------------------------------------");
		
		Iterator itr=s1.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		// List iterator is only for list implemented classes
		
		
		
		
		
		
	}
	
}
