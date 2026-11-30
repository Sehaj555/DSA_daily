package questions;
import java.util.*;

public class QueueBasics {
	
	// follows fifo
	// 10    20    30    40
	// front             rear 
	//(deletion)       (insertion)
	
	/* Eg. initially 10->20->30
	 *     enqueue(40) => 10->20->30->40
	 *     deQueue() => 20->30->40
	 *     peek() => 20 (element at front) */
	
	
	public static void main(String[] args) {
		
        // Queue is a java interface here it stores Integer type of element
		// LinkedList is a class which implements Queue interface here
		
		/* Important Queue methods
		 * q.add(x) , q.offer(x)
		 * q.remove(), q.poll()  
		 * q.element(), q.peek() - returns front without removing
         * q.isEmpty() , q.size() 
         * 
         *  q.offer() - returns false if insertion fails
         *  q.poll() - returns null if queue is empty
         *  q.peek() - returns null if queue is empty
         *  q.remove() and q.element() throw exceptions when queue is empty*/
		Queue<Integer> q=new LinkedList<>();
//		Queue<Integer> q=new ArrayDeque<>(); can also use this
		q.add(10);
		q.add(20);
		q.add(30);
		q.add(40);
		
		System.out.println(q);  // [10, 20, 30, 40]
		
	}
	
	

}
