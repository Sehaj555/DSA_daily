package collections;
import java.util.Vector;

public class VectorDemo {
	
	public static void main(String[] args) {
		
		Vector v=new Vector();
		
		v.add(10);   // collection method
		v.add(1,"apple");  // list method
		v.addElement("mango"); // vector method
		
		System.out.println(v);
		System.out.println(v.firstElement()); // 10
		System.out.println(v.lastElement()); // mango
		
		v.add(null);
		v.add(null);
		
		v.removeFirst();
		System.out.println(v); // [apple, mango, null, null]
		v.removeLast();
		System.out.println(v);// [apple, mango, null]
		
		v.setElementAt("aaaa",2);
		System.out.println(v); // [apple, mango, aaaa]
		
	}

}
