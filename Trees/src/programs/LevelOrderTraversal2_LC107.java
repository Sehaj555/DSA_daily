package programs;

public class LevelOrderTraversal2_LC107 {
	
	public List<List<Integer>> levelOrderBottom(TreeNode root) {

        List<List<Integer>> ans=new LinkedList<>();
        if(root==null) return ans;

        Queue<TreeNode> q=new LinkedList<>();

        q.offer(root);
        while(!q.isEmpty()){
            
            int levelNum=q.size();
            List<Integer> subAns=new LinkedList<>();
            for(int i=0;i<levelNum;i++){
                TreeNode current=q.poll();
                subAns.add(current.val);

                if(current.left!=null) q.offer(current.left);
                if(current.right!=null) q.offer(current.right);
            }
            // just iserting every fresh subAns at 0th index, it produces the desired result
            ans.add(0,subAns);
        }
        return ans;   
        
    }

}
