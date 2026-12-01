package leetcode;
import java.util.*;

public class NumberOfRecentCalls_LC933 {
	
	class RecentCounter {
	    Queue<Integer> q=new ArrayDeque<>();

	    public RecentCounter() {
	        
	    }
	    
	    public int ping(int t) {

	        int lower=t-3000;
	        q.offer(t);
	        while(!q.isEmpty() && q.peek()<lower){
	            q.poll();
	        }
	        return q.size();
	    }
	}

	/**
	 * Your RecentCounter object will be instantiated and called as such:
	 * RecentCounter obj = new RecentCounter();
	 * int param_1 = obj.ping(t);
	 */

}
