package leetcode;

import leetcode.Q19RemoveNthNodeFromEnd.ListNode;

public class Q19Optimal {
	
	class ListNode{
		int data;
		ListNode next;
		public ListNode(int data){
			this.data=data;
			next=null;
		}
	}
	
	public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next=head; // dummy->1->2->3->4->5->null
        ListNode slow=dummy;
        ListNode fast=dummy;
        
        /// slow    [n nodes]     fast
        for(int i=0;i<n;i++){ // move fast n steps ahead
            fast=fast.next;
        }
        // by the time slow reaches n-1th node, fast reaches end
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        return dummy.next;
    }

}
