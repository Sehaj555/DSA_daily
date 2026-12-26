package dp_arrays;

public class ClimbingStairs_LC70 {
	
	// space optimized solution
	public int climbStairs(int n) {
	       if(n==1) return 1;
	       int[] dp=new int[n+1];
	       dp[1]=1;
	       dp[2]=2;
	       for(int i=3;i<=n;i++){
	        dp[i]=dp[i-1]+dp[i-2];
	       }
	       return dp[n];
	    }
	
	
	// acceptable in interview but space not optimized
	public int climbStairs_2D(int n) {
	       
	       int[] steps={1,2};

	       // steps -> weights
	       // n -> W

	       // if n=0 and steps={} => 1 way (keep standing where u are)
	       // 1+2 and 2+1 will be different here

	       int len=2;

	       int[][] t=new int[len+1][n+1];

	       for(int i=0;i<len+1;i++){
	        for(int j=0;j<n+1;j++){
	           if(i==0) t[i][j]=0;
	           if(j==0) t[i][j]=1;
	        }
	       }

	       for(int j=1;j<n+1;j++){
	        for(int i=1;i<len+1;i++){
	            if(steps[i-1]<=j){
	                t[i][j]=t[len][j-steps[i-1]]+t[i-1][j];
	            } else {
	                t[i][j]=t[i-1][j];
	            }
	        }
	       }

	       return t[len][n];

	    }

}
