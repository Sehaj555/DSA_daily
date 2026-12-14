package bfs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import bfs.LeftViewOfBST.Node;

public class RightViewOfBinaryTree {
	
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
	
	
	public static List<Integer> rightView(Node root) {
		
		List<Integer> result=new ArrayList<>();
        if(root==null) return result;

        Queue<Node> q=new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            int levelSize=q.size();
            List<Integer> subAns=new ArrayList<>();
            for(int i=0;i<levelSize;i++){
                Node current=q.poll();
                subAns.add(current.data);
                if(current.left!=null) q.offer(current.left);
                if(current.right!=null) q.offer(current.right);
            }
            result.add(subAns.get(subAns.size()-1));
        }

        return result; // [1, 6, 7, 8, 10]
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
			
			System.out.println(rightView(root));
			
	}

}
