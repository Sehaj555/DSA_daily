package basics;
import java.util.*;

public class AdjacencyGraphHashmap {
	public static void main(String[] args) {
		
		int n=5;
	
		HashMap<Integer, ArrayList<Integer>> graph=new HashMap<>();
		
		for(int i=0;i<n;i++) {
			graph.put(i, new ArrayList<>());
		}
		
		int[][] edges= {
				{0,1}, {0,3}, {1,2}, {1,3}, {2,3}  
		};
		
		for(int[] edge:edges) {
			int u=edge[0];
			int v=edge[1];
			
			graph.get(u).add(v);
			graph.get(v).add(u);
		}
		
		for(int i=0;i<n;i++) {
			System.out.println(i+" -> "+graph.get(i));
		}
		
		
	}
}
