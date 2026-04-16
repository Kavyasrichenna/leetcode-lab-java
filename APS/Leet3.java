import java.util.*;
public class Leet3 {
    public static int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];
        for (int i=0;i<nums.length;i++) res[i]=nums[i]*nums[i];
        Arrays.sort(res);
        return res;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortedSquares(new int[]{-4,-1,0,3,10})));
    }
}
!javac Leet3.java
!java Leet3
