package leetcode;
import java.util.*;

public class KeysAndRooms_LC841 {
	
	 public boolean canVisitAllRooms(List<List<Integer>> rooms) {
	        int room=0;
	        boolean[] visited=new boolean[rooms.size()];
	        
	        dfs(room, rooms, visited);

	        for(boolean visitedRoom:visited){
	            if(!visitedRoom){
	                return false;
	            }
	        }
	        
	        return true;
	        
	    }

	    public void dfs(int room, List<List<Integer>>rooms, boolean[] visited){
	    
	        visited[room]=true;
	        for(int key: rooms.get(room)){
	            if(!visited[key]){
	                dfs(key, rooms, visited);
	               
	            }
	        }
	        

	    }

}
