package leetcode;

public class ZeroOneKnapsack_Memoization {
	
static int[][] t=new int[1001][1001];
    
    static{
        for(int[] row:t){
            java.util.Arrays.fill(row,-1);
        }
    }
   
   
    static int zeroOneKnapsack(int val[], int weight[], int n, int capacity){
        if(n==0 || capacity==0){
            return 0;
        }
        
        if(t[n][capacity]!=-1) return t[n][capacity];
        
        if(weight[n-1]<=capacity){
            return t[n][capacity]=Math.max(
                            val[n-1]+zeroOneKnapsack(val,weight,n-1,capacity-weight[n-1]),
                            zeroOneKnapsack(val,weight,n-1,capacity)
                          );
        } else if(weight[n-1]>capacity){
            return t[n][capacity]=zeroOneKnapsack(val,weight,n-1,capacity);
        }
        
       return 0;
  }

}
