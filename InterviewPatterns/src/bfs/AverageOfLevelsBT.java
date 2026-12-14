package bfs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import bfs.LeftViewOfBST.Node;

public class AverageOfLevelsBT {
	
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
	
	
	public static List<Integer> averageOfLevels(Node root) {
		
		List<Integer> ans=new ArrayList<>();
		if(root==null) return ans;
		
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		
		while(!q.isEmpty()) {
			int levelSize=q.size();
			int sum=0;
			int average=0;
			
			for(int i=0;i<levelSize;i++) {
				Node current=q.poll();
				sum+=current.data;
			
				if(current.left!=null) q.offer(current.left);
				if(current.right!=null) q.offer(current.right);
			}
			average=sum/levelSize;
			ans.add(average);
		}
		
		return ans; // [1, 4, 5, 6, 9] 
		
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
			
			System.out.println(averageOfLevels(root));
			
	}

}
