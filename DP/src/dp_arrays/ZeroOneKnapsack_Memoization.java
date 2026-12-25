package dp_arrays;

public class ZeroOneKnapsack_Memoization {
	
	 static int[][] t=new int[1001][1001];
	  static{
	      for(int[] row:t){
	          java.util.Arrays.fill(row,-1);
	      }
	  }
	  static int subsetSum(int a[], int n, int sum){
	      
	      if(sum==0) return 1;
	      if(n==0) return 0;
	      
	      if(t[n][sum]!=-1) return t[n][sum];
	      
	      if(a[n-1]<=sum){
	          return t[n][sum]=subsetSum(a,n-1,sum-a[n-1]) | subsetSum(a,n-1,sum);
	      } else {
	          return t[n][sum]=subsetSum(a,n-1,sum);
	      }

}
