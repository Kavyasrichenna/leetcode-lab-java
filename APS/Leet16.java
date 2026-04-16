import java.util.*;
public class Leet16 {
    public static List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> res=new ArrayList<>();
        res.add(new ArrayList<>());
        for(int num:nums){
            List<List<Integer>> newList=new ArrayList<>();
            for(List<Integer> curr:res){
                List<Integer> temp=new ArrayList<>(curr);
                temp.add(num);
                newList.add(temp);
            }
            res.addAll(newList);
        }
        return res;
    }
    public static void main(String[] args){
        System.out.println(subsets(new int[]{1,2,3}));
    }
}
!javac Leet16.java
!java Leet16
