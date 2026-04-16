class ListNode {
    int val; ListNode next;
    ListNode(int x){val=x;}
}
public class Leet4 {
    public static ListNode detectCycle(ListNode head) {
        ListNode slow=head, fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                slow=head;
                while(slow!=fast){
                    slow=slow.next;
                    fast=fast.next;
                }
                return slow;
            }
        }
        return null;
    }
    public static void main(String[] args){
        System.out.println("Cycle detection ready");
    }
}
!javac Leet4.java
!java Leet4
