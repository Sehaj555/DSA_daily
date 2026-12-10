package heaps;
import java.util.*;

// array -> stones where stones[i]=weight of a stone

// take 2 heaviest stones and smash them.
// if both stones have equal weight, both are destroyed
// if not then greater weight one survives with weight equal to difference between their weights
// repeat till one 1 stone left

// we use max heap because
// - The largest element is always at index 0
// we can retrieve it in O(1).
// we can remove it in O(log n).
// we can insert a new stone in O(log n)

// if using a normal array, one might have to search through entire array to find max the remove it then repeat and stuff

public class LastStoneWeight_LC1046 {
	
	public int lastStoneWeight(int[] stones) {

        // PriorityQueue is a minHeap by default so we reverse it to make it maxHeap
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());

        for(int stone:stones){
            pq.offer(stone);
        }

        while(pq.size()>1){

            int first=pq.poll();// stone with highest weight
            int second=pq.poll(); // stone with second highest weight

            int diff=first-second;
            if(diff>0){
                pq.offer(diff);
            }
        }

        return pq.isEmpty() ? 0:pq.poll();
        
    }

}
