package dp_arrays;

public class ZeroOneKnapsack_TopDown {
	
	static int zeroOneKnapsack(int val[], int weight[], int n, int capacity){
        int[][] t=new int[n+1][capacity+1];
        for(int i=0;i<n+1;i++){
            for(int j=0;j<capacity+1;j++){
                if(i==0 || j==0) t[i][j]=0;
            }
        }
        
        for(int i=1;i<n+1;i++){
            for(int j=1;j<capacity+1;j++){
                if(weight[i-1]<=j){
                    t[i][j]=Math.max(val[i-1]+t[i-1][j-weight[i-1]], 
                                     t[i-1][j]);
                } else {
                    t[i][j]=t[i-1][j];
                }
            }
        }
      return t[n][capacity];
  }

}
