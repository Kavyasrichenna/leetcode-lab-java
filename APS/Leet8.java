import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int x){ val=x; }
}

public class Leet8 {

    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        dfs(root, 0, res);
        return res;
    }

    static void dfs(TreeNode node, int depth, List<Integer> res){
        if(node==null) return;
        if(depth==res.size()) res.add(node.val);
        dfs(node.right, depth+1, res);
        dfs(node.left, depth+1, res);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);

        System.out.println(rightSideView(root));
    }
}

!javac Leet8.java
!java Leet8
