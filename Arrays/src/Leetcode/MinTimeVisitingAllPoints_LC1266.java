package Leetcode;
import java.util.*;

public class MinTimeVisitingAllPoints_LC1266 {
	
	public int minTimeToVisitAllPoints(int[][] points) {
        int total_time=0;
        for (int i=0;i<points.length-1;i++){
            int[] p1=points[i];
            int[] p2=points[i+1];
            
            int x1=p1[0];
            int y1=p1[1];
            int x2=p2[0];
            int y2=p2[1];
            
            int time=Math.max(Math.abs(x1-x2), Math.abs(y1-y2));
            total_time+=time;
            
        }
        return total_time;
    }

}
