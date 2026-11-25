package leetcode;
import java.util.*;

public class FindIfPathExists_LC1971 {
	
	public boolean validPath(int n, int[][] edges, int source, int destination) {

        ArrayList<ArrayList<Integer>> graph=new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        
       for(int[] edge:edges){
           int u=edge[0];
           int v=edge[1];

           graph.get(u).add(v);
           graph.get(v).add(u);
       }
       boolean[] visited = new boolean[n];
       return dfs(graph, source, destination, visited);

    }

    public boolean dfs(ArrayList<ArrayList<Integer>> graph, int node, int destination, boolean[] visited){

        // if current node is destination dfs should return true
        if(node==destination) return true;

        // marking the current node visited
        visited[node]=true;

        for(int neighbour:graph.get(node)){
            if(!visited[neighbour]){
                if(dfs(graph, neighbour, destination, visited)) {
                return true;
                }
            }
        }
        return false;

    }

}
