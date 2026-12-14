package Leetcode;

public class MissingNumber_LC268 {
	
	public int missingNumber(int[] nums) {

        int length=nums.length;
        int actualSum=0;
        int arraySum=0;

        for(int i=0;i<=length;i++){
            actualSum+=i;
        }

        for(int i=0;i<length;i++){
            arraySum+=nums[i];
        }
        
        return actualSum-arraySum;


        
    }
}
