package leetcode;

public class SwapNodesInPairs_LC24 {
	
public ListNode swapPairs(ListNode head) {
        
        // dummy->1->2->3->4
        // Node1 replaced by Node2
        // Node2 replaced by Node1
        // dummy Node1 Node2 -> imp nodes

        ListNode dummy=new ListNode(0);
        ListNode prev=dummy;
        dummy.next=head;
        while(prev.next!=null && prev.next.next!=null){
            ListNode first=prev.next;
            ListNode second=first.next;
            first.next=second.next;
            second.next=first;
            prev.next=second;
            prev=first;
        }
        return dummy.next;

    }

}
