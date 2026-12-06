package collections;
import java.util.ArrayList;

public class ArrayListDemo2 {
	
	public static void main(String[] args) {
		
		ArrayList al1=new ArrayList();
		
		al1.add(10);
		al1.add(60);
		al1.add(40); // removed 
		al1.add(90);
		al1.add(50);
		
		System.out.println(al1); // [10, 60, 40, 90, 50]
		al1.remove(2);
		System.out.println(al1); // [10, 60, 90, 50]
		
//		al1.remove(60);
//		System.out.println(al1); // error because 60 is an object not an index
//		
		System.out.println(al1.contains(10));
		System.out.println(al1.indexOf(90));
		
	}

}
