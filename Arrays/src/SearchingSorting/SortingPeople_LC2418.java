package SearchingSorting;
import java.util.*;

public class SortingPeople_LC2418 {
	
	public String[] sortPeople(String[] names, int[] heights) {

        int n=heights.length;
        HashMap<Integer, String> map=new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(heights[i],names[i]);
        }

        Arrays.sort(heights);

        String[] result=new String[n];
        for(int i=0;i<n;i++){
            result[i]=map.get(heights[n-i-1]);
        }

        return result;
        
    }

}
