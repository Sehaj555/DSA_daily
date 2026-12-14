package basics;

import java.util.*;

public class bfs {
	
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
