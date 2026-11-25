package leetcode;
import java.util.*;

class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}

public class CloneGraph_LC133 {
	
	 public Node cloneGraph(Node node) {

	        HashMap<Node, Node> map=new HashMap<>();

	        // if graph is null return null
	        if(node==null){
	            return null;
	        }

	        return dfs(node,map);
	       
	    }

	    public Node dfs(Node node, HashMap<Node,Node> map) {

	        // checking if the map already contains a node
	        if(map.containsKey(node)){
	            return map.get(node);
	        }

	        // cloning the current node
	        Node clone=new Node(node.val);
	        map.put(node, clone);

	        // cloning all the neighbours
	        for(Node neighbor: node.neighbors){
	            clone.neighbors.add(dfs(neighbor,map));
	        }

	        return clone;
	    }

}
