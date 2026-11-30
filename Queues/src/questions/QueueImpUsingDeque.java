package questions;
import java.util.*;

public class QueueImpUsingDeque {
	
	// Deque => double ended queue
	// Use deque more and use linkedlist if specifically asked to 
	
	// in deque one can add and remove elements from both ends
	
	
	
	public static void main(String[] args) {
		
		Deque<Integer> dq=new ArrayDeque<>();
		
		dq.offerFirst(10);
		System.out.println(dq);  // [10]
		
		dq.offerFirst(20);
		System.out.println(dq); // [20, 10]
		
		dq.offerLast(30);
		System.out.println(dq); // [20, 10, 30]
		
		dq.offerLast(40);
		System.out.println(dq); // [20, 10, 30, 40]
        
		System.out.println(dq.peekFirst()); // 20
		System.out.println(dq.peekLast()); // 40
		
		System.out.println(dq.size());
		
		// ArrayDeque can NOT store null values
//		dq.offerFirst(null);
//		System.out.println(dq);
		
		
		
		
	}

}
