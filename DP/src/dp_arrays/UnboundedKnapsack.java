package dp_arrays;

public class UnboundedKnapsack {
	
	public int unboundedKnapsack(int[]vals, int[] weights, int n, int W) {
		
		int[][] t=new int[n+1][W+1];
		
		for(int i=0;i<n+1;i++) {
			for(int j=0;j<W+1;j++) {
				if(i==0 || j==0) t[i][j]=0;
			}
		}
		
		for(int i=1;i<n+1;i++) {
			for(int j=1;j<W+1;j++) {
				if(weights[i-1]<=j) {
					t[i][j]=Math.max(vals[i-1]+t[i][j-weights[i-1]], t[i-1][j]);
				} else {
					t[i][j]=t[i-1][j];
				}
			}
		}
		
		return t[n][W];
		
	}
	
	public static void main(String[] args) {
	    UnboundedKnapsack obj = new UnboundedKnapsack();

	    test(obj, new int[]{10, 40, 50, 70}, new int[]{1, 3, 4, 5}, 8, 110);
	    test(obj, new int[]{10, 30, 20}, new int[]{5, 10, 15}, 100, 300);
	    test(obj, new int[]{15, 50}, new int[]{1, 3}, 8, 130);
	    test(obj, new int[]{10}, new int[]{2}, 0, 0);   // zero capacity
	    test(obj, new int[]{10}, new int[]{5}, 3, 0);   // nothing fits
	}

	private static void test(UnboundedKnapsack obj, int[] vals, int[] weights,
	                         int W, int expected) {
	    int result = obj.unboundedKnapsack(vals, weights, vals.length, W);
	    System.out.println("W=" + W + " expected=" + expected + " got=" + result
	            + (result == expected ? " PASS" : " FAIL"));
	}
	
	/*
	 * W=8 expected=110 got=110 PASS
W=100 expected=300 got=300 PASS
W=8 expected=130 got=130 PASS
W=0 expected=0 got=0 PASS
W=3 expected=0 got=0 PASS*/

}
