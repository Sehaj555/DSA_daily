package Leetcode;
import java.util.*;

public class MajorityElementII_LC229 {
	
	public List<Integer> majorityElement(int[] nums) {

        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        List<Integer> result=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(map.get(nums[i])>Math.abs(nums.length/3)){
                if(!result.contains(nums[i])){
                    result.add(nums[i]);
                }
            }
        }
        return result;
        
    }

}
