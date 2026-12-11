package programs;
import java.util.*;

class TreeNode {
	     int val;
	     TreeNode left;
	     TreeNode right;
	     TreeNode() {}
	     TreeNode(int val) { this.val = val; }
	     TreeNode(int val, TreeNode left, TreeNode right) {
	         this.val = val;
	         this.left = left;
	         this.right = right;
	     }
	 }

public class BTConstructUsingPreorderInorder_LC105 {
	
	Map<Integer, Integer> inOrderIndexMap=new HashMap<>();
    int preorderIndex=0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        // first element of preorder is the root 
        // then we locate the root in inOrder
        // preorder identifies the root and inorder identifies the left and right subtrees

        // to find root in inorder for whole tree as well as subtrees, instead of iterating again and again we can use hashmap to retrieve any index that we want

        
        for(int i=0;i<inorder.length;i++){
            inOrderIndexMap.put(inorder[i],i);
        }
        
        return construct(preorder, 0, inorder.length-1);
        
    }

    public TreeNode construct(int[] preorder, int inStart, int inEnd){
        // base case - no elements left
        if(inStart>inEnd) return null;

        // first element in preorder is root
        int rootValue=preorder[preorderIndex];
        preorderIndex++;

        // starting to build tree
        TreeNode root=new TreeNode(rootValue);
        
        // finding root position in inorder
        int rootIndex=inOrderIndexMap.get(rootValue);

        // constructing left subtree
        root.left=construct(preorder, inStart, rootIndex-1);

        // construcing right subtree
        root.right=construct(preorder, rootIndex+1, inEnd);

        return root;

    }

}
