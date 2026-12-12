package bfs;
import java.util.*;

public class bfsUsingQueue {
	
	// in bfs always think about number of connected components
	
	public static void bfs(int[][] G, int s) {
		int vertices=G.length;
		
		// visited initialized to false
		boolean[] visited=new boolean[vertices];
		
		Queue<Integer> q=new LinkedList<>();
		q.add(s);
		// once offered to q, s becomes visited
		visited[s]=true;
				
		while(!q.isEmpty()) {
			int current=q.poll();
			System.out.println(current+" ");
			
			for(int i=0;i<vertices;i++) {
				if(G[current][i]==1 && !visited[i]) {
					visited[i]=true;
					q.add(i);
				}
			}
		}
		System.out.println();;
	}

}
