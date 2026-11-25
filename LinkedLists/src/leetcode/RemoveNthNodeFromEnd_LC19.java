package leetcode;

public class RemoveNthNodeFromEnd_LC19 {
	
	public ListNode removeNthFromEnd(ListNode head, int n) {

        // two pointer + dummy node
        // TC O(n)     SC O(1)

        ListNode fast=head;


        for(int i=0;i<n;i++){
            fast=fast.next;
        }

        if(fast==null){
            return head.next;
        }

        ListNode slow=head;
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        return head;
        
    }

}
