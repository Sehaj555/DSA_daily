package questions;


public class ReverseQueueArr {

	int front=-1; int rear=-1;
	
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
	
}
