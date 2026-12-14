package programs;
import java.util.*; 

public class MinDepthOfBT_LC111 {
	
	public int minDepth(TreeNode root) {

        if(root==null) return 0;
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);

        int levelNum=1;

        while(!q.isEmpty()){
            
            int levelSize=q.size();
            for(int i=0;i<levelSize;i++){
                TreeNode current=q.poll();
                // finding the first node which has zero children
                if(current.left==null && current.right==null){
                    return levelNum;
                }

                if(current.left!=null) q.offer(current.left);
                if(current.right!=null) q.offer(current.right);
            }
            levelNum++;

        }
        return levelNum;
    }

}
