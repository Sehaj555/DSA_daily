package programs;
import java.util.*;

public class ZigZagTraversal_LC103 {
	
	 public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

	        List<List<Integer>> zigzag=new ArrayList<>();

	        // if root is null return empty list
	        if(root==null) return zigzag;

	        // initializing queue for level order traversal
	        Queue<TreeNode> q=new LinkedList<>();
	        q.offer(root); // adding root to the queue;

	        // false means normal level order traversal
	        // true means first store in stack and then store in queue
	        boolean flag=false; // for first level, fag is false;

	        while(!q.isEmpty()){

	            // size is number of nodes in a level
	            int size=q.size();

	            // initializing level list
	            List<Integer> level=new ArrayList<>();

	            // initializing stack for zigzag lifo
	            Stack<Integer> st=new Stack<>();

	            for(int i=0;i<size;i++){
	                TreeNode node=q.poll();

	                if(flag==true) st.add(node.val);
	                else level.add(node.val);

	                if(node.left!=null) q.add(node.left);
	                if(node.right!=null) q.add(node.right);
	            }

	            // flipping the flag for every alternate level
	            flag=!flag;

	            while(!st.isEmpty()){
	                level.add(st.pop());
	            }
	            zigzag.add(level);

	        }

	        return zigzag;

	    }



}
