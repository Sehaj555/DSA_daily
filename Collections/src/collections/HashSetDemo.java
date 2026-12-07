package collections;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {
	
	public static void main(String[] args) {
		
		HashSet hs=new HashSet(); 
		hs.add(10);
		hs.add("apple");
		hs.add(100.23);
		
		hs.add(true);
		hs.add("xyz");
		hs.add(null);
		hs.add(10);
		
		System.out.println(hs); // [null, apple, 100.23, xyz, 10, true]
		// it doesn't follow insertion order
		
		Iterator itr=hs.iterator();
		while(itr.hasNext()) {
			System.out.print(itr.next()+" ");
		} // null apple 100.23 xyz 10 true 
	}

}
