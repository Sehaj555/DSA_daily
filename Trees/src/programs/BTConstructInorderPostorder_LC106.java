package programs;
import java.util.*;

public class BTConstructInorderPostorder_LC106 {

	Map<Integer, Integer> map=new HashMap<>();
    int postOrderIndex;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
    	
    	// root is always the last index of postorder
        postOrderIndex=postorder.length-1;

        // putting inorder elements and indices in map for easier retrieval of indices
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }

        return construct(postorder, 0, inorder.length-1);
    }
        public TreeNode construct(int[] postorder, int inStart, int inEnd){

            if(inStart>inEnd) return null;

            // getting the root
            int rootValue=postorder[postOrderIndex];
            postOrderIndex--;

            TreeNode root=new TreeNode(rootValue);

            int rootIndex=map.get(rootValue);

            root.right=construct(postorder, rootIndex+1, inEnd);
            root.left=construct(postorder, inStart, rootIndex-1);
            
            return root;

        }
        
	
}
