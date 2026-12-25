package dp_arrays;

public class HouseRobber_LC198 {
	
    public int rob(int[] nums) {
    	
    	// try optimizing

        // either you pick or u leave
        // either u rob the current house => if u do => u cant rob previous i. => nums[i]+dp[i-2]
        // dp[i] tells if we traverse from 0->i how much max money is there to rob
        // or u dont 
        // dp[i]=max(nums[i]+dp[i-2], dp[i-1])
        // edge cases
        // dp[0]=nums[0]
        // dp[1]=max(nums[0], nums[1])
        int n=nums.length;
        if(n==1) return nums[0];
        int[] dp=new int[n];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0], nums[1]);

        for(int i=2;i<n;i++){
            // either u pick or u don't
            int pick=nums[i]+dp[i-2];
            int notPick=dp[i-1];
            dp[i]=Math.max(pick, notPick);
        }

        return dp[n-1];
        
        
        
        
        // nums=[2 7 9 3 1]
        // n=5    dp=[0 0 0 0 0]
        // n!=1 => skip
        // dp[0]=nums[0] => dp=[2 0 0 0 0]
        // dp1=max(2,7) => dp=[2 7 0 0 0]

        // i=2 => nums[2]=9 and dp[2-2]=dp[0]=2
        // hence pick=9+2=11 and notPick=7
        // dp[2]=max(11,7) => dp=[2 7 11 0 0]

        // i=3 => nums[3]=3 and dp[3-2]=dp[1]=7
        // hence pick=3+7=10 and notPick=dp[3-1]=dp[2]=11
        // dp[3]=max(11,10)=11 => dp=[2 7 11 11 ]

        // i=4 => nums[4]=1 and dp[4-2]=dp[2]=11
        // hence pick=1+11=12 and notPick=dp[4-1]=dp[3]=11
        // dp[4]=max(12,11)=12 => dp=[2 7 11 11 12]

        // return dp[4]=12 ans 

    }

}
