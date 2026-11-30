package leetcode;

public class ImplementCircularQueue_LC622 {
	
	int[] arr;
    int front;
    int rear;

    public ImplementCircularQueue_LC622(int k) {

        arr=new int[k];
        front=-1;
        rear=-1;
        
    }
    
    public boolean enQueue(int value) {
        if(isFull()) return false; //  if queue is full then return false
        if(isEmpty()) front=0;// if queue is empty then front=0
        // because arr[-1] is invalid hence in case we are inserting for the first time we make front=0

        rear=(rear+1)%arr.length;
        arr[rear]=value;
        return true;

        
    }
    
    public boolean deQueue() {

        if(isEmpty()) return false;
        if(front==rear){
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
    
    public boolean isEmpty() {
        return front==-1;
    }
    
    public boolean isFull() {
        return (rear+1)%arr.length==front;
    }

}
