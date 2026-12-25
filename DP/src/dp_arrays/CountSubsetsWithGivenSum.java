package dp_arrays;

// constraints => 1 ≤ arr.size() ≤ 103
//                0 ≤ arr[i], target ≤ 103

public class CountSubsetsWithGivenSum {
	
	static int countSubsets(int[] arr, int target) {

        int n=arr.length;
        int[][] t=new int[n+1][target+1];

//	    for(int i=0;i<n+1;i++){
//			for(int j=0;j<target+1;j++){
//			     if(i==0) t[i][j]=0;
//			     if(j==0) t[i][j]=1;
//			}
//		}
        
        t[0][0]=1;
 // in case we are given zeros in array, we anyways have to recalculate j=0 column so no point in initializing it and 
 // for i=0 row, java array elements be default are declared 0

		for(int i=1;i<n+1;i++){
			 for(int j=0;j<target+1;j++){
			     if(arr[i-1]<=j){
			         t[i][j]=t[i-1][j-arr[i-1]] + t[i-1][j];
			     }else {
			         t[i][j]=t[i-1][j];
			     }
			 }
		}

		return t[n][target];


    }

}
