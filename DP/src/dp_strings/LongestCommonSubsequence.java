package dp_strings;
import java.util.*;

public class LongestCommonSubsequence {
	
	static int[][] t=new int[1001][1001];
	static {
		for(int[] row:t) {
			Arrays.fill(row, -1);
		}
	}
	
	public static int lcs(String X, String Y, int m, int n) {
		
		if(n==0 || m==0) return 0;
		if(t[m][n]!=-1) return t[m][n];
		
		if(X.charAt(m-1)==Y.charAt(n-1)) {
			return t[m][n]=1+lcs(X,Y,m-1,n-1);
		} else {
			return t[m][n]=Math.max(lcs(X, Y, m-1,n), lcs(X,Y, m, n-1));
		}
		
	}
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String X=sc.next();
		String Y=sc.next();
		
		int ans=lcs(X,Y, X.length(), Y.length());
		System.out.println(ans);
	}

}
