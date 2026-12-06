package ques;

//Maximum Subarray (Kadane's Algo)

public class Q2 {

	static int maxSubArr(int[] nums) {
		int currSum=nums[0];
		int max=Integer.MIN_VALUE;
		
		for(int i=1;i<nums.length;i++) {
			currSum+=nums[i];
			if(currSum>max) {
				max=currSum;
			}
			if(currSum<0)
				currSum=0;
		}
		return max;
	}
	
}
