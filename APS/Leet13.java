import java.util.*;
public class Leet13 {
    public static int numUniqueEmails(String[] emails){
        Set<String> set=new HashSet<>();
        for(String email:emails){
            String[] parts=email.split("@");
            String local=parts[0].split("\\+")[0].replace(".","");
            set.add(local+"@"+parts[1]);
        }
        return set.size();
    }
    public static void main(String[] args){
        System.out.println(numUniqueEmails(
            new String[]{"a.b+c@gmail.com","ab@gmail.com"}));
    }
}
!javac Leet13.java
!java Leet13
