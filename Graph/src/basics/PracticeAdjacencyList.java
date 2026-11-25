package basics;
import java.util.*;

public class PracticeAdjacencyList {
	
	public static void main(String[] args) {
		
        // FOR UNDIRECTED GRAPH
		int n=5;
		ArrayList<ArrayList<Integer>>graph=new ArrayList<>();
		
		for(int j=0;j<n;j++) {
			graph.add(new ArrayList<>());
		}
		
		int[][] edges= {
				{0,1},{0,2},{1,3},{2,4},{3,4}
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

		System.out.println();
		
		// FOR DIRECTED GRAPH
		ArrayList<ArrayList<Integer>>newGraph=new ArrayList<>();
		int N=5;
		
		for(int i=0;i<N;i++) {
			newGraph.add(new ArrayList<>());
		}
		
		// edges are the same as previous one
		for(int[] edge: edges) {
			int u=edge[0];
			int v=edge[1];
			
			newGraph.get(u).add(v);
		}
		
		for(int i=0;i<N;i++) {
		    System.out.println(i+" -> "+newGraph.get(i));
		}
		
	}
}
