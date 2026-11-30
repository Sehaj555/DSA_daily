package questions;
import java.util.*;


public class QueueImp {
	
	public static void main(String[] args) {
		
		Queue<Integer> q=new LinkedList<>();
		
		q.offer(10);
		q.offer(20);
		q.offer(30);
		
		int x=q.poll();
		System.out.println(x);
		
		System.out.println(q.peek());
		
		if(q.isEmpty()) {
			System.out.println("Queue is empty.");
		} else {
			System.out.println("Queue is not empty");
		}
		
		System.out.println(q.size());
		
		while(!q.isEmpty()) {
			System.out.print(q.poll()+" ");
		}
		
		
		
		// practice
		Queue<Integer> queue=new LinkedList<>();
		q.offer(5);
		q.offer(10);
		q.offer(15);
		q.offer(20);
		q.offer(25);
		
		System.out.println(q);
		
		q.poll();
		q.poll();
		
		System.out.println(q.peek());
		q.offer(100);
		
		System.out.println(q);
		System.out.println(q.size());
		
		
	}

//	10
//	20
//	Queue is not empty
//	2
//	20 30 
	
	
	
	
}
