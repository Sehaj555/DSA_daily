package leetcode;
import java.util.*;

public class PalindromeLinkedList_LC234 {
	
public boolean isPalindrome(ListNode head) {
        
        if(head==null || head.next==null) return true;

        List<Integer> list=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            list.add(temp.val);
            temp=temp.next;
        }

        int i=0;
        int j=list.size()-1;

        while(i<j){
            if(!list.get(i).equals(list.get(j))){
                return false;
            }
            i++;
            j--;
        }
        return true;

    }

}
