package collections;
import java.util.Stack;

public class StackDemo {
	public static void main(String[] args) {
		
		Stack s=new Stack();
		
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		
		System.out.println(s.peek()); // 40
		System.out.println(s);  // [10, 20, 30, 40]
		
		s.pop(); // 40 popped
		System.out.println(s.pop()); //30
		System.out.println(s); // [10, 20]
		
		System.out.println(s.empty()); // false
		System.out.println(s.isEmpty()); // false
		
		s.push(null);
//		s.push(10);
		s.push(null);
		System.out.println(s); // [10, 20, null, 10, null]
		
		System.out.println(s.search(10));
		System.out.println(s.search(50)); // -1
	}

}
