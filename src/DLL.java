import java.util.*;
public class DLL {

    private Node head;
    private Node tail;
    public void insertFirst(int val){
        Node node=new Node(val);
        node.next=head;
        node.prev=null;
        if(head != null) {
            head.prev = node;
        }
        head=node;
    }
    public void display(){
        Node node=head;
        Node last=null;
        while(node != null){
            System.out.print(node.value+"->");
            last=node;
            node=node.next;
        }
        System.out.println("END");
        System.out.println("print in reverse");
        while(last != null){
            System.out.print(last.value+"->");
            last=last.prev;
        }
        System.out.println("START");
    }

    public void insertLast(int val){
        Node node =new Node(val);
        Node last=head;
        node.next=null;
        if(head == null){
            head=node;
            return;
        }
        while(last.next != null){
            last=last.next;
        }
        last.next=node;
        node.prev=last;

    }
    public void insert(int after,int val){
        Node node=new Node(val);
        Node p=find(after);
        if(p==null){
            System.out.println("does not found");
        }
        node.next=p.next;
        p.next=node;
        node.prev=p;
        if(node.next != null){
            node.next.prev=node;
        }
    }
    public Node find(int val){
        Node node=head;
        while(node!=null){
            if(node.value==val ){
                return node;
            }
            node=node.next;
        }
        return null;
    }


    private class Node{
        int value;
        Node next;
        Node prev;
        public Node(int val){
            this.value=val;
        }
        public Node(int val,Node next,Node prev){
            this.value=val;
            this.next=next;
            this.prev=prev;
        }
    }
}
