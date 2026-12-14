package basics;
import java.util.*;

public class AdjacencyListGraph {
	
	public static void main(String[] args) {
		
		int n=4;
		ArrayList<ArrayList<Integer>> graph=new ArrayList<>();
		for(int i=0;i<n+1;i++) {
			graph.add(new ArrayList<>());
		}
		
//		graph.get(0).add(1); graph.get(0) retrieves inner list at index 0
//                           .add(1) inserts 1 into that inner list
//		graph.get(1).add(0);
//		graph.get(0).add(3);
//		graph.get(3).add(0);
		
		int[][] edges= {
				{0,1}, // 0->1
				{0,3}, // 0->3
				{1,2}, // 1->2
				{1,3}, // 1->3
				{2,3}  // 2->3
		};
		
		for(int[] edge:edges) {
			int u=edge[0];
			int v=edge[1];
			
			graph.get(u).add(v);
			graph.get(v).add(u);
			
		}
		
		for(int i=0;i<n;i++) {
			System.out.println(i+"->"+graph.get(i));
		}
		
		// IMPLEMENTING DFS
		
		boolean visited[]=new boolean[n];
		System.out.println("DFS Traversal");
		dfs(0,graph,visited);
		
		// IMPLEMENTING BFS
		boolean[] visitedBFS = new boolean[n];
		System.out.println("\nBFS Traversal");
		bfs(0, graph, visitedBFS);
		
	}
	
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
	
	public static void bfs(int start, ArrayList<ArrayList<Integer>> graph, boolean[] visited) {
		Queue<Integer> queue=new LinkedList<>();
		
		// mark starting node as visited
		visited[start]=true;
		
		// add starting node to queue
		queue.offer(start);
		
		while(!queue.isEmpty()) {
			int node=queue.poll();
			System.out.println(node+" ");
			
			for(int neighbour:graph.get(node)) {
				if(!visited[neighbour]) {
					visited[neighbour]=true;
					queue.offer(neighbour);
				}
			}
		}
	}
	
	

}
