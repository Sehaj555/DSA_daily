package questions;
import java.util.*;


public class ReverseQueueArr {

	int front=-1; int rear=-1;
	
	// array implementation
	void reverseQueue(int q[]){
	    if(front==-1 || rear<front){
	        return;
	    }
	    int i=front;
	    int j=rear;
	    while(i<j) {
	        int temp=q[i];
	        q[i]=q[j];
	        q[j]=temp;
	        i++;
	        j--;
	    }
	}
	
	// any other implementation
	void reverseQueue(Queue<Integer> q) {
		Stack<Integer> s=new Stack<>();
		while(!q.isEmpty()) {
			s.push(q.poll());
		}
		while(!s.isEmpty()) {
			q.offer(s.pop());
		}
	}
	
}
