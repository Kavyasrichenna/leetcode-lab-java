class ListNode {
    int val; ListNode next;
    ListNode(int x){val=x;}
}
public class Leet5 {
    public static ListNode middleNode(ListNode head){
        ListNode slow=head, fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args){
        System.out.println("Middle node ready");
    }
}
!javac Leet5.java
!java Leet5
