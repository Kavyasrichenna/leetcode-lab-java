import java.util.*;
public class Leet6 {
    public static boolean isValid(String s){
        Stack<Character> st=new Stack<>();
        for(char c:s.toCharArray()){
            if(c=='(') st.push(')');
            else if(c=='{') st.push('}');
            else if(c=='[') st.push(']');
            else{
                if(st.isEmpty()||st.pop()!=c) return false;
            }
        }
        return st.isEmpty();
    }
    public static void main(String[] args){
        System.out.println(isValid("()[]{}"));
    }
}
!javac Leet6.java
!java Leet6
