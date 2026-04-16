class MyCircularDeque {
    int[] arr;
    int front, rear, size, cap;

    public MyCircularDeque(int k){
        cap=k;
        arr=new int[k];
        front=0; rear=-1; size=0;
    }

    public boolean insertLast(int val){
        if(size==cap) return false;
        rear=(rear+1)%cap;
        arr[rear]=val;
        size++;
        return true;
    }

    public boolean deleteFront(){
        if(size==0) return false;
        front=(front+1)%cap;
        size--;
        return true;
    }

    public int getFront(){
        return size==0?-1:arr[front];
    }
}

public class Leet9 {
    public static void main(String[] args){
        MyCircularDeque dq=new MyCircularDeque(3);
        dq.insertLast(1);
        dq.insertLast(2);
        System.out.println(dq.getFront());
    }
}

!javac Leet9.java
!java Leet9
