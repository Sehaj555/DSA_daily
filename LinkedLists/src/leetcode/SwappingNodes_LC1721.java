package leetcode;

public class SwappingNodes_LC1721 {
	
	public ListNode swapNodes(ListNode head, int k) {

        if(head==null || head.next==null) return head;

        ListNode curr=head;
        for(int i=1;i<k;i++){
            curr=curr.next;
        }

        ListNode first=curr;
        ListNode second=head;

        while(curr.next!=null){
            curr=curr.next;
            second=second.next;
        }

        int temp=first.val;
        first.val=second.val;
        second.val=temp;

        return head;
        
    }

}
