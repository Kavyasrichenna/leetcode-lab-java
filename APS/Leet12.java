import java.util.*;
public class Leet12 {
    public static boolean isHappy(int n){
        Set<Integer> set=new HashSet<>();
        while(n!=1){
            if(set.contains(n)) return false;
            set.add(n);
            int sum=0;
            while(n>0){
                int d=n%10;
                sum+=d*d;
                n/=10;
            }
            n=sum;
        }
        return true;
    }
    public static void main(String[] args){
        System.out.println(isHappy(19));
    }
}
!javac Leet12.java
!java Leet12
