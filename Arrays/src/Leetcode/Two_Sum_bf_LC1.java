package Leetcode;

public class Two_Sum_bf_LC1 {
	
	
	    public int[] twoSum(int[] nums, int target) {

	        int first=0;
	        int sec=0;

	        // TC=O(n2)

	        for(int i=0;i<nums.length;i++){
	            first=nums[i];
	            for(int j=i+1;j<nums.length;j++){
	                sec=nums[j];
	                if(first+sec==target){
	                    return new int[]{i, j};
	                }
	            }
	        }

	        return new int[]{};
	        
	    }
	

}
