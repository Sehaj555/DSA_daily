package collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {
	
	public static void main(String[] args) {
		
		List li=new ArrayList();
		li.add(10);
		li.add("deepak");
		li.add("rahul");
		
		// forward retrieval one by one
		Iterator itr=li.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}

}

