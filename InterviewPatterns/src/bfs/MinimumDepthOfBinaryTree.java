package bfs;

import java.util.*;

public class MinimumDepthOfBinaryTree {
	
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
	
	public static int minDepth(Node root) {
		
		if(root==null) return 0;
		
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		
		int levelNum=1;
		
		while(!q.isEmpty()) {
			int levelSize=q.size();
			for(int i=0;i<levelSize;i++) {
				Node current=q.poll();
				if(current.left==null && current.right==null) {
					return levelNum;
				}
				if(current.left!=null) q.offer(current.left);
				if(current.right!=null) q.offer(current.right);
				
			}
			levelNum++;
			
		}
		
		return levelNum;
		
	}
	
	public static void main(String[] args) {
		
		Node root=new Node(1);
		
		root.left=new Node(2);
		root.left.left=new Node(3);
		root.left.right=new Node(5);
		root.left.left.right=new Node(4);
		
		root.right=new Node(6);
		root.right.right=new Node(7);
		root.right.right.left=new Node(8);
		root.right.right.left.left=new Node(9);
		root.right.right.left.right=new Node(10);
		
		System.out.println(minDepth(root));
		
	}

}
