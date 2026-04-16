
class TreeNode {
    int val;
    TreeNode left,right;
    TreeNode(int x){val=x;}
}

public class Leet11 {

    public static boolean hasPathSum(TreeNode root,int sum){
        if(root==null) return false;
        if(root.left==null && root.right==null)
            return sum==root.val;

        return hasPathSum(root.left,sum-root.val) ||
               hasPathSum(root.right,sum-root.val);
    }

    public static void main(String[] args){
        TreeNode root=new TreeNode(5);
        root.left=new TreeNode(4);
        root.right=new TreeNode(8);
        root.left.left=new TreeNode(11);

        System.out.println(hasPathSum(root,20));
    }
}

!javac Leet11.java
!java Leet11
