package mainQuestions;

public class StackUsingArray {
	
	int stack[];
	int top;
	int capacity;
	
	
	StackUsingArray(int size){
		capacity=size;
		stack=new int[capacity];
		top=-1;
	}
	
	public void push(int value) {
		if(top==capacity-1) {
			System.out.println("Stack Overflow");
			return;
		}
		top++;
		stack[top]=value;
		
	}
	
	public int pop() {
		if(top==-1) {
			System.out.println("Stack Underflow");
			return -1;
		}
		int ans= stack[top];
		top--;
		return ans;
		
	}
	
	public int peek() {
		if(top==-1) {
			System.out.println("Stack is Empty");
			return -1;
		}
		return stack[top];
	}
	
	public boolean isEmpty() {
		return top==-1;
	}
	
	public int size() {
		return top+1;
	}
	
	public void display() {
		for(int i=top;i>=0;i--) {
			System.out.println(stack[i]);
		}
	}
	
	
	public static void main(String[] args) {
		StackUsingArray s=new StackUsingArray(5);
		
		s.push(10);
		s.push(20);
		s.push(30);
		
		s.display();
		
		System.out.println(s.peek());
		System.out.println(s.size());
		System.out.println(s.pop());
		
	}
	
//	30
//	20
//	10
//	30
//	3
//	30

}
