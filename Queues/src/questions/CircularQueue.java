package questions;

public class CircularQueue {

	int[] arr;
	int front;
	int rear;
	
	public CircularQueue(int k) {
		// initializing queue of capacity k
		arr=new int[k]
		
	    // initially no elements in queue
		front=-1;
		rear=-1;
	}
	
	public boolean isEmpty() {
		return front==-1;
	}
	
	public boolean isFull() {
		return (rear+1)%arr.length==front;
	}
	
	public boolean enQueue(int value) {
		if(isFull()) return false; // if queue is full => no insertion
		if(isEmpty()) front=0; // 
		
		rear=(rear+1)%arr.length; // move rear using condition
		arr[rear]=value;// insert the value at rear 
		return true;
	}
	
	public boolean deQueue() {
		if(isEmpty()) return false;
		if(front==rear) { // if only one element exists => front and rear return to the values when they were initialized 
			front=-1;
			rear=-1;
		} else {
			front=(front+1)%arr.length;
		}
		
		return true;
	}
	
	public int Front() {
		if(isEmpty()) return -1;
		return arr[front];
	}
	
	public int Rear() {
		if(isEmpty()) return -1;
		return arr[rear];
	}
	
}
