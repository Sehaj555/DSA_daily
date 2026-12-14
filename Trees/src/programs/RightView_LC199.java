package programs;
import java.util.*;

public class RightView_LC199 {
	
	public List<Integer> rightSideView(TreeNode root) {

        List<Integer> result=new ArrayList<>();
        if(root==null) return result;

        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            int levelSize=q.size();
            List<Integer> subAns=new ArrayList<>();
            for(int i=0;i<levelSize;i++){
                TreeNode current=q.poll();
                subAns.add(current.val);
                if(current.left!=null) q.offer(current.left);
                if(current.right!=null) q.offer(current.right);
            }
            result.add(subAns.get(subAns.size()-1));
        }

        return result;

    }

}
