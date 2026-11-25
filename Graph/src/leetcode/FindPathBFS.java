package leetcode;
import java.util.*;

public class FindPathBFS {
	
	public boolean validPath(int n, int[][] edges, int source, int destination) {

        // we  are given n and edges => make the graph
        HashMap<Integer, ArrayList<Integer>> graph=new HashMap<>();

        for(int i=0;i<n;i++){
            graph.put(i, new ArrayList<>());
        }
        
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited=new boolean[n];
        if(bfs(graph, source, destination, visited)) return true;
        return false;    
        
    }

    public boolean bfs(HashMap<Integer, ArrayList<Integer>> graph, int node, int destination, boolean[] visited){
        
        Queue<Integer> queue=new LinkedList<>();
        visited[node]=true;

        queue.offer(node);

        while(!queue.isEmpty()){
            node = queue.poll();
            if(node==destination) return true;
            for(int neighbour:graph.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    queue.offer(neighbour);
                }
            }
        }
        return false;
    }

}
