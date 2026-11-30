package questions;
import java.util.*;

public class QueueImpUsingDeque {
	
	// Deque => double ended queue
	// Use deque more and use linkedlist if specifically asked to 
	
	// in deque one can add and remove elements from both ends
	
	// addFirst(), addLast(), removeFirst(), removeLast()
	// offerFirst(), offerLast(), pollFirst(), pollLast()
	
	// size(), peekFirst(),  peekLast()
	
	
	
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
		
		System.out.println(dq.size()); // 4
		System.out.println(dq);
		
		
		
		// ArrayDeque can NOT store null values
//		dq.offerFirst(null);
//		System.out.println(dq);
		
		
		
		
	}

}
