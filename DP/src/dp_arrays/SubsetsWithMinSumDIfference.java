package dp_arrays;
import java.util.*;

// constraints  arr[i]=positive . this solution wont work if array has negative elements too
// 1 ≤ arr.size() ≤ 102
// 1 ≤ arr[i] ≤ 103

public class SubsetsWithMinSumDIfference {
	
	public int minDifference(int nums[]) {
        
        
        int n=nums.length;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        boolean[][] t=new boolean[n+1][sum+1];

        for(int i=0;i<n+1;i++){
            for(int j=0;j<sum+1;j++){
                if(i==0) t[i][j]=false;
                if(j==0) t[i][j]=true;
            }
        }

        for(int i=1;i<n+1;i++){
            for(int j=1;j<sum+1;j++){
                if(nums[i-1]<=j){
                    t[i][j]=t[i-1][j-nums[i-1]] || t[i-1][j];
                }else {
                    t[i][j]=t[i-1][j];
                }
            }
        }

        ArrayList<Integer> list=new ArrayList<>();
        for(int j=0;j<=sum/2;j++){
            if(t[n][j]==true){
                list.add(j);
            }
        }

        int min=Integer.MAX_VALUE;
        for(int k=0;k<list.size();k++){
            min=Math.min(min, sum-(2*list.get(k)));
        }

        return min;
 
    }

}
