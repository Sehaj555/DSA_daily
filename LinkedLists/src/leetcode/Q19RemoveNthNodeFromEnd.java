package leetcode;

public class Q19RemoveNthNodeFromEnd {
	
	class ListNode{
		int data;
		ListNode next;
		public ListNode(int data){
			this.data=data;
			next=null;
		}
	}
	
	 public ListNode removeNthFromEnd(ListNode head, int n) {
	        if(head==null) return null;
	        int size=0;
	        ListNode temp=head;
	        while(temp!=null){
	            size++;
	            temp=temp.next;
	        }

	        n=size-n+1;

	        ListNode delNode=head;
	        if(n==1) {
	            head=head.next;
	            delNode.next=null;
	            return head;
	        }

	        temp=head;
	        for(int i=1;i<n-1;i++){
	            temp=temp.next;
	        }
	        delNode=temp.next;
	        temp.next=delNode.next;
	        return head;

	    }

}
