package questions;
import java.util.*;

public class DailyTemperatures_LC739 {
	
	public int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        int[] ans=new int[n];

        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && temperatures[i]>temperatures[st.peek()]){
                int pday=st.pop();
                ans[pday]=i-pday;
            }
            st.push(i);
        }
        return ans;
    }

}
