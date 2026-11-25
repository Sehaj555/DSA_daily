package Leetcode;
import java.util.*;

public class FindAllMissingNumbers_LC448 {
	
	public List<Integer> findDisappearedNumbers(int[] nums) {

        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            hs.add(nums[i]);
        }

        List<Integer> expected=new ArrayList<>();
        for(int i=1;i<nums.length+1;i++){
            expected.add(i);
        }

        List<Integer> ans=new ArrayList<>();
        for(int num:expected){
            if(!hs.contains(num)){
                ans.add(num);
            }
        }

        return ans;
        
    }

}
