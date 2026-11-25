package leetcode;

public class LinkedListCycle2_LC142 {
	
	public ListNode detectCycle(ListNode head) {

        if(head==null || head.next==null) return null;

        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                slow=head;
                while(fast!=slow){
                    slow=slow.next;
                    fast=fast.next;
                }
                return slow;
            }
        }
        return null;
    }

}
