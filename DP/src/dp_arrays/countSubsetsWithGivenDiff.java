package dp_arrays;

public class countSubsetsWithGivenDiff {
	
    public int countSubsetSum(int[] arr, int sum){
        
        int n=arr.length;
        int[][] t=new int[n+1][sum+1];
        
        t[0][0]=1;
        
        for(int i=1;i<n+1;i++){
            for(int j=0;j<sum+1;j++){
                if(arr[i-1]<=j){
                    t[i][j]= t[i-1][j-arr[i-1]]+t[i-1][j];
                }else{
                    t[i][j]= t[i-1][j];
                }
            }
        }
        return t[n][sum];
    }
    
    public int countPartitions(int[] arr, int diff) {
        
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        
        int k=diff+sum;
        
        if(k%2!=0) return 0;  // if diff+sum is odd hence no such subsets exist
        
        return countSubsetSum(arr, k/2);
        
    }

}
