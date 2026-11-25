package Leetcode;
import java.util.*;

public class NumbersSmallerThanCurrNum_LC1365 {
	
	public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] sorted=nums.clone();
        Arrays.sort(sorted); // nums=[1,2,2,3,8]
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<sorted.length;i++){
            if(!map.containsKey(sorted[i])){
                map.put(sorted[i],i);  // map=> {1:0, 2:1, duplicate, 3:3, 8:4}
            }
        }

        int[] result=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            result[i]=map.get(nums[i]);
        }
        return result;
    }

}
