package Leetcode;
import java.util.*;

public class PascalsTriangle_LC118 {
	
	public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();
        
        // i=0,1,2,3,4 (i controls number of rows)
        for(int i=0;i<numRows;i++){
        	
            List<Integer> row=new ArrayList<>();
            // j controls number of elements in rows
            for(int j=0;j<=i;j++){ // j<=i because each row has i+1 elements
                if(j==0||j==i){
                    row.add(1); // first and last element of row will be 1 
                } else {
                    row.add(ans.get(i - 1).get(j - 1) + ans.get(i - 1).get(j));
                }
            }
            ans.add(row);
        }
        return ans;
    }

}
