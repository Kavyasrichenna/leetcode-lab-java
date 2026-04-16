import java.util.*;
public class Leet7 {
    public static boolean validateStackSequences(int[] pushed,int[] popped){
        Stack<Integer> st=new Stack<>();
        int j=0;
        for(int x:pushed){
            st.push(x);
            while(!st.isEmpty() && st.peek()==popped[j]){
                st.pop(); j++;
            }
        }
        return st.isEmpty();
    }
    public static void main(String[] args){
        System.out.println(validateStackSequences(
            new int[]{1,2,3,4,5},
            new int[]{4,5,3,2,1}
        ));
    }
}
!javac Leet7.java
!java Leet7
