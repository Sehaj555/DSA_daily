package leetcode;

public class DesignLinkedList_LC707 {
	
	class MyLinkedList {

	    class Node {
	        int val;
	        Node next;
	        Node(int val){
	            this.val=val;
	            next=null;
	        }
	    }
	    // declared as class level var
	    Node head;
	    public MyLinkedList() {
	        head=null;
	    }
	    
	    public int length(){
	        int len=0;
	        Node temp=head;
	        while(temp!=null){
	            len++;
	            temp=temp.next;
	        }
	        return len;
	    }
	    
	    public int get(int index) {
	        int n=length();
	        if(index<0 || index>=n || head==null) return -1;
	        Node temp=head;
	        for(int i=0;i<index;i++){
	            temp=temp.next;
	        }   
	        return temp.val;
	        
	    }
	    
	    public void addAtHead(int val) {
	        Node newNode=new Node(val);
	        if(head==null){
	            head=newNode;
	            return;
	        }
	        newNode.next=head;
	        head=newNode;
	    }
	    
	    public void addAtTail(int val) {
	        Node newNode=new Node(val);
	        if(head==null){
	            head=newNode;
	            return;
	        }
	        
	        Node temp=head;
	        while(temp.next!=null){
	            temp=temp.next;
	        }
	        temp.next=newNode;
	        
	    }
	    
	    public void addAtIndex(int index, int val) {
	        int n=length();
	        Node newNode=new Node(val);
	        if(index<0 || index>n) return;
	        if(index==0){
	            addAtHead(val);
	            return;
	        }
	        Node temp=head;

	        for(int i=0;i<index-1;i++){
	            temp=temp.next;
	        }
	        Node next=temp.next;
	        temp.next=newNode;
	        newNode.next=next;
	        
	    }
	    
	    public void deleteAtIndex(int index) {

	        int n=length();
	        if(index<0 || index>=n || head==null) return;
	        if(index==0){
	            head=head.next;
	            return;
	        }
	        Node temp=head;
	        for(int i=0;i<index-1;i++){
	            temp=temp.next;
	        }
	        Node next=temp.next.next;
	        temp.next=next;


	        
	    }
	}

}
