package bfs;

import java.util.*;

public class ZigZagTraversalOfBT {
	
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
	
	public static void zigzagTraversal(Node root) {
		
		List<List<Integer>>ans=new ArrayList<>();
		if(root==null) {
			System.out.println(ans);
			return;
		}
		
        Queue<Node> q=new LinkedList<>();
        q.offer(root);
        
        boolean flag=false; // false because because we want to traverse first level normally
        
        while(!q.isEmpty()) {
        	int levelSize=q.size();
        	List<Integer> subAns=new ArrayList<>();
        	Stack<Integer> st=new Stack<>();
        	
        	for(int i=0;i<levelSize;i++) {
        		
        		Node current=q.poll();
        		int currData=current.data;
        		if(!flag) subAns.add(currData);
        		if(flag) st.push(currData);
        		
        		if(current.left!=null) q.offer(current.left);
        		if(current.right!=null) q.offer(current.right);
        	}
        	flag=!flag;
        	while(!st.isEmpty()) {
        		subAns.add(st.pop());
        	}
        	ans.add(subAns);      	
        }
        
        System.out.println(ans); // [[1], [6, 2], [3, 5, 7], [8, 4]]
		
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
		
		zigzagTraversal(root);
		
	}

}
