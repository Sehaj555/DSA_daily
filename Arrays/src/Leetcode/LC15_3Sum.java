package Leetcode;
import java.util.*;g

public class LC15_3Sum {
	
	public List<List<Integer>> threeSum(int[] nums) {
		// because we need to return multiple triplets
        List<List<Integer>>result=new ArrayList<>();
        
        // sorting to use two pointers efficiently + skipping duplicate elements
        Arrays.sort(nums);
        int n=nums.length;

        // fixing first number
        for(int i=0;i<n-2;i++){

        	// eg [-4, -1, -1, 0, 1, 2]
        	// if i=1, fixed element=-1
        	// if i=2, fixed element=-1 again 
            if(i>0 && nums[i]==nums[i-1]){
            	// i>0 because if i=0, i-1 isnt accessible
                continue; // to save computation we skip this iteration
            }

            // eg [-4,   -1  , -1, 0, 1,  2  ]
            //      i   left            right
            int left=i+1;
            int right=nums.length-1;

            while(left<right){
                int sum=nums[i]+nums[left]+nums[right];
                if(sum==0){
                	// Arrays.asList() => creates a list of passed 3 numbers
                    result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    // one valid combination found hence move pointers
                    left++;
                    right--;

                    while(left<right && nums[left]==nums[left-1]){
                        left++; // again same check as that of i
                    }

                    while(left<right && nums[right]==nums[right+1]){
                        right--; // similar to that of i
                    }
                }
                else if(sum<0) left++; // if sum<target => add bigger number => left++
                else right--; // if sum>target => try addng smaller number => right --;
            } 
        }
        return result;
    }

}
