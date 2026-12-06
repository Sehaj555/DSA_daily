package collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ListDemo {
	
	public static void main(String[] args) {
		
		List l=new ArrayList();
		
		// List is an index based data structure
		l.add(10);
		l.add(20);
		l.add(30);
		
//		l.add(1,10); // IndexOutOfBoundsException
//		l.add(20);
		
		System.out.println(l);
		
		Iterator itr=l.iterator();  // only forward iteration
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		System.out.println("---------------------------------");
		
		ListIterator litr=l.listIterator(); // forward + backward iterationhttp://www.msftconnecttest.com/redirectFD
		while(litr.hasNext()) {
			System.out.println(litr.next());
		}
		
		System.out.println("---------------------------------");
		
		while(litr.hasPrevious()) {
			System.out.println(litr.previous());
		}
		
		
	}

}
