package Leetcode;
import java.util.*;

public class ContainsDuplicateII_LC219 {
	
	public boolean containsNearbyDuplicate(int[] nums, int k) {
       // hasmap to track elements and their indices
        HashMap<Integer, Integer> map=new HashMap<>();
        // looping over array to compare elements
        for(int i=0;i<nums.length;i++){
        	// if map contains the current element
            if(map.containsKey(nums[i])){
                int prevIdx=map.get(nums[i]); // get i from (element,i) which is previous index of current element
                if(i-prevIdx<=k){ // check the condition
                    return true;
                }
            }
            map.put(nums[i], i); // insert into map
        }
        return false;
        
    }

}
