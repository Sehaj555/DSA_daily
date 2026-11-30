package mainQuestions;

public class StackUsingLL {
	
	class Node{
		int data;
		Node next;
		
		Node(int data){
			this.data=data;
			this.next=null;
		}
	}
	
	Node top=null;
	
	public void push(int value) {
		Node newNode=new Node(value);
		newNode.next=top;
		top=newNode;
	}
	
	public int pop() {
		if(top==null) {
			System.out.println("Stack Overflow");
			return -1;
		}
		int removed=top.data;
		top=top.next;
		
		return removed;
	}
	
    public int peek() {
    	if(top==null) {
    		System.out.println("Stack is Empty");
    		return -1;
    	}
    	return top.data;
    }
    
    public boolean isEmpty() {
    	return top==null;
    }
    
    public void display() {
    	Node temp=top;
    	while(temp!=null) {
    		System.out.println(temp.data);
    		temp=temp.next;
    	}
    }

    
    public static void main(String[] args) {
		StackUsingLL s=new StackUsingLL();
		
		s.push(10);
		s.push(20);;
		s.push(30);
		
		s.display();
		
		System.out.println("Top: "+s.peek());
		System.out.println("Removed: "+s.pop());
		
		s.display();
		
		
//		30
//		20
//		10
//		Top: 30
//		Removed: 30
//		20
//		10
		
    }
}
