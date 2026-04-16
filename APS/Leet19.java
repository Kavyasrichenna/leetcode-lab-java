import java.util.*;

class TreeNode {
    int val;
    TreeNode left,right;
    TreeNode(int x){val=x;}
}

public class Leet19 {

    public static int kthSmallest(TreeNode root,int k){
        Stack<TreeNode> st=new Stack<>();
        while(true){
            while(root!=null){
                st.push(root);
                root=root.left;
            }
            root=st.pop();
            k--;
            if(k==0) return root.val;
            root=root.right;
        }
    }

    public static void main(String[] args){
        TreeNode root=new TreeNode(3);
        root.left=new TreeNode(1);
        root.right=new TreeNode(4);
        root.left.right=new TreeNode(2);

        System.out.println(kthSmallest(root,1));
    }
}

