package basics;

import java.util.ArrayList;

public class dfs {
	
	public static void dfs(int node, ArrayList<ArrayList<Integer>> graph, boolean[] visited) {
		// marking current node as visited
		visited[node]=true;
		System.out.println(node+" ");
		for(int neighbour:graph.get(node)) {
			if(!visited[neighbour]) {
				dfs(neighbour,graph,visited);
			}
		}
	}

}
