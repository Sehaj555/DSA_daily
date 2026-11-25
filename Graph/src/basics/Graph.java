package basics;

public class Graph {
	
	public static void main(String[] args) {
		int n=4;
		int[][] graph=new int[n][n];
		
		graph[0][1]=1;
		graph[1][0]=1;
		
		graph[0][3]=1;
		graph[3][0]=1;
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(graph[i][j]+" ");
			}
			System.out.println();
		}
	}
	
	

}
