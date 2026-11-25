package Leetcode;
import java.util.*;

public class LC454_4Sum2 {
	
	public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {

        // storing pair sums 
        // eg nums1 = [1, 2], nums2 = [-2, -1], nums3 = [-1, 2], nums4 = [0, 2]
        // we need a+b+c+d=0

        // iteration1:-
        //a=-1, b=-2
        // sum= 1+(-2)=-1
        // map=[-1->1]

        // iteration2:-
        //a=1, b=-1
        // sum=1-1=0
        // map=[-1->1, 0->1]

        // iteration3:-
        // a=2, b=-2 => sum=0 => map=[-1->1, 0->2]

        // iteration4:-
        // a=2, b=-1 => sum=1 => map=[-1->1, 0->2, 1->1]
        HashMap<Integer, Integer> map=new HashMap<>();

        for(int a:nums1){
            for(int b:nums2){
                int sum=a+b;
                map.put(sum, map.getOrDefault(sum,0)+1);
            }
        }

       // a+b+c+d=0 => a+b=-(c+d)

       // iter1:- c=-1, d=0=> sum=-1 =>map.getOrDefault(-(-1),0), map contains 1 => count =1

       // iter2:- c=-1, d=2=> sum=1 => map contains 1 => count becomes 2

       // iter3:- c=2, d=0 => sum=2 => map doesnt contain 2 as key => count=2

       // iter4:- c=2, d=2 => sum=4 => map doesnt contain 4 as key
        int count=0;
        for(int c:nums3){
            for(int d:nums4){
                int sum=c+d;
                count+=map.getOrDefault(-sum,0);
            }
        }
        return count;
        
    }

}
