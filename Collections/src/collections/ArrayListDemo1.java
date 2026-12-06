package collections;
import java.util.ArrayList;

public class ArrayListDemo1 {
	
	public static void main(String[] args) {
		
		// ArrayList is an index based data structure
		ArrayList al1=new ArrayList();
		
		// It can store heterogeneous and duplicate data
		// can store multiple nulls
		al1.add(10);
		al1.add("Riya");
		al1.add('c');
		al1.add(null);
		al1.add(1,40.012);
		al1.add(null);
		al1.add(50);
		al1.add(10);
		
		System.out.println(al1);
		//[10, 40.012, Riya, c, null, null, 50, 10] insertion order followed
		// sorting order not followed
		
		ArrayList al2=new ArrayList();
		al2.add(120);
		al2.add("Sehaj")
		al2.add(20);
		
		al1.addAll(al2); //adding all elements(Objects) of al2 into al1
		
		
	}

}
