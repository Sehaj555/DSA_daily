package Leetcode;

public class MissingNumber_LC268 {
	
	public int missingNumber(int[] nums) {

        int length=nums.length;
        int actualSum=0;
        int expectedSum=0;
        for(int i=0;i<length;i++){
            actualSum+=nums[i];
        }

        for(int i=0;i<length+1;i++){
            expectedSum+=i;
        }
        if(expectedSum-actualSum!=0) return expectedSum-actualSum;
        return 0;


        
    }

}
