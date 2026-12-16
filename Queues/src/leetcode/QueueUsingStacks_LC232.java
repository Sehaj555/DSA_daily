package leetcode;
import java.util.*;

public class QueueUsingStacks_LC232 {
	
	class MyQueue {

	    Stack<Integer> s1=new Stack<>(); // to receive elements
	    Stack<Integer> s2=new Stack<>(); // to retrieve elements in queue order

	    public MyQueue() {
	        
	    }
	    
	    public void push(int x) {
	        s1.push(x); // every incoming element goes to s1. 
	    }
	    
	    public int poll() {

	        if(s2.isEmpty()){
	            while(!s1.isEmpty()){
	                s2.push(s1.pop());
	            }
	        }
	        return s2.pop();
	        
	    }
	    
	    public int peek() {

	        if(s2.isEmpty()){
	            while(!s1.isEmpty()){
	                s2.push(s1.pop());
	            }
	        }
	        return s2.peek();
	        
	    }
	    
	    public boolean empty() {
	        return s1.isEmpty() && s2.isEmpty();
	    }
	}

}
