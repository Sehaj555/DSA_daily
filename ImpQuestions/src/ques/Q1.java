package ques;
import java.util.*;
// Longest increasing subsequence
// dp[i]=length of lis ending at index i

public class Q1 {
	
	static int lis(int[] nums) {
		int n=nums.length, best=1;
		int[] dp=new int[n];
		Arrays.fill(dp,1);
		for(int i=0;i<n;i++) {
			for(int j=0;j<i;j++) {
				if(nums[j]<nums[i]) dp[i]=Math.max(dp[i], dp[j]+1);
			}
			best=Math.max(best, dp[i]);
		}
		return best;
	}

}
