package collections;
import java.util.TreeSet;
import java.util.SortedSet;

public class TreeSetDemo {
	
	public static void main(String[] args) {
		
		TreeSet ts=new TreeSet();
		
		SortedSet s=new TreeSet();
		
		ts.add(40);
		ts.add(60);
		ts.add(20);
		ts.add(30);
//		ts.add("apple");//  ClassCastException because only homogeneous data allowed
//		ts.add(null);  //NullPointerException (null values not allowed in TreeSet)
//		ts.add(false);
		ts.add(10);
		ts.add(40); // duplicates not allowed
		System.out.println(ts); // [10, 20, 30, 40, 60] sorted order followed
		// doesn't follow insertion order
		
		s.add("apple");
		s.add("mango");
		s.add("manhwa");
		s.add("grapes");
		s.add("banana");
		System.out.println(s);//  [apple, banana, grapes, mango, manhwa]
		
	}

}
