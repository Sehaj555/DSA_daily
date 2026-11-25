package hashmaps;
import java.util.*;

public class SortCharactersByFrequency_LC451 {
	
	 public String frequencySort(String s) {

	        // "tree"
	        HashMap<Character, Integer> map=new HashMap<>();
	        for(char ch:s.toCharArray()){
	            map.put(ch,map.getOrDefault(ch,0)+1); // map.getOrDefault checks the current count of ch, adds1 and updates. If ot mapped it returns 0.
	        }
	        // t->1
	        // t->1 r->1
	        // t->1 r->1 e->1
	        // t->1 r->1 e->2

	        PriorityQueue<Character> pq=new PriorityQueue<>((a, b) -> map.get(b) - map.get(a));
	        // Java's priority queue is minHeap by default. (lowest->highest2)
	        // eg a=t, b=e => map.get(e)-map.get(t)=>2-1=1 (+ve) => a has lower prority than b
	        // result => descending frequency order (highest->lowest)
	        
	        pq.addAll(map.keySet()); // map.keySet() -> returns all unique characters from map
	        StringBuilder sb=new StringBuilder();
	        while(!pq.isEmpty()){
	            char ch=pq.poll();
	            int count=map.get(ch); // getting the freq of ch
	            for(int i=0;i<count;i++){
	                sb.append(ch); // adding ch to string builder, the number of times it occured originally
	            }
	        }
	        return sb.toString(); // returning the result.
	    }

}
