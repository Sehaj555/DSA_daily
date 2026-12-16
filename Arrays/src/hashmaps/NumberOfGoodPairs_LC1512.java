package hashmaps;
import java.util.*;

public class NumberOfGoodPairs_LC1512 {
	
	public int numIdenticalPairs(int[] nums) {

		// HashMap is being used to store the freq of elements if nums.
		// that how many times this number has appeared before the current element
        HashMap<Integer, Integer> map=new HashMap<>();

        // count stores the number of good pairs
        int count=0;

        for(int i=0;i<nums.length;i++){
        	
        	// every previous occurrence of this number can form one good pair with the current number
        	// So add its previous occurrences'number to count
            count+=map.getOrDefault(nums[i],0);
            
            // store the current occurrence
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        
        // return the total number of good pairs
        return count;
        
    }

}
