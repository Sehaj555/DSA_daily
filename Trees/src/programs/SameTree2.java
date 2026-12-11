package programs;
import java.util.*;


public class SameTree2 {
	
	public boolean isSameTree(TreeNode p, TreeNode q) {

        ArrayList<Integer> list1=new ArrayList<>();
        ArrayList<Integer> list2=new ArrayList<>();

        preOrder(p, list1);
        preOrder(q, list2);

        return list1.equals(list2);
        
    }

    private static void preOrder(TreeNode root, ArrayList<Integer> list){
        if(root==null) {
            list.add(null);
            return;
        }

        list.add(root.val);
        preOrder(root.left, list);
        preOrder(root.right, list);

    }

}
