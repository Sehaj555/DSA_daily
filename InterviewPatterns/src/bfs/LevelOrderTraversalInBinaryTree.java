package bfs;
import java.util.*;

public class LevelOrderTraversalInBinaryTree {
	
	static class Node{
		int data;
		Node left;
		Node right;
		Node(int data){
			this.data=data;
			left=null;
			right=null;
		}
	}
	
	public static void levelOrderTraversal(Node root) {
		
		List<List<Integer>> ans=new ArrayList<>();
		if(root==null) {
			System.out.println(ans);
			return;
		}
		
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		
		while(!q.isEmpty()) {
			int levelSize=q.size();
			List<Integer> subAns=new ArrayList<>();
			for(int i=0;i<levelSize;i++) {
				Node current=q.poll();
				int currData=current.data;
				subAns.add(currData);
				
				if(current.left!=null) q.offer(current.left);
				if(current.right!=null) q.offer(current.right);
			}
			ans.add(subAns);
		}
		
		System.out.println(ans);//  [[1], [2, 6], [3, 5, 7], [4, 8]]
	}
	
	public static void main(String[] args) {
		
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(6);
		
		root.left.left=new Node(3);
		root.left.right=new Node(5);
		root.left.left.right=new Node(4);
		
		root.right.right=new Node(7);
		root.right.right.left=new Node(8);
		
		levelOrderTraversal(root);
		
	}

}
