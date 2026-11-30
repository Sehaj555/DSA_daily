package questions;
import java.util.*;

// Queue implemented using linked list in java

public class ReverseQueue {
	
	
	static void enQueue(Queue<Integer> q, int data) {
		q.add(data);
	}
	
	static int deQueue(Queue<Integer> q) {
		if(q.isEmpty()) return -1;
		return q.remove();
	}
	
    
	static void reverseQueue(Queue q) {
		
		// initializing stack for reversing queue
		Stack<Integer> s=new Stack<>();
		
		// putting queue elements in stack until stack isn't empty
		while(!q.isEmpty()) {
			s.push(deQueue(q));
		}
		
		
		// putting stack elements in queue until stack is empty
		while(!s.isEmpty()) {
			enQueue(q,s.pop());
		}
	}
	
	
	public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        enQueue(q, 10);
        enQueue(q, 20);
        enQueue(q, 30);
        enQueue(q, 40);

        reverseQueue(q);

        System.out.println(q);
    }
	
	
}
