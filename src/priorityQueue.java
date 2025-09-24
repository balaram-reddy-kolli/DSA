import java.util.*;
class Node{
    int val;
    int priority;

    Node next;
    Node (int v ,int p){
        this.val=v;
        this.priority=p;
    }
}
public class priorityQueue {
    static Node head=null;
    static Node tail=null;
    static boolean isEmpty(){
        if(head==null){
            return true;
        }
        return false;
    }
    static void enqueue(int v,int p){
        Node node = new Node(v,p);
        if(head == null){
            head=node;
        }
        else if(head.priority>p){
            node.next=head;
            head=node;
        }else {

            Node temp = head;
            Node prev=null;
            while (temp!=null && temp.priority <= p) {
                prev=temp;
                temp = temp.next;
            }
            if(temp!=null) {
                node.next = temp;
                prev.next = node;
            }else{
                prev.next=node;
            }
        }
    }
    static int dequeue(){
        if(isEmpty()){
            System.out.println("Empty");
            return -1;
        }
        Node cur=head;
        Node prev=null;
        while(cur.next!=null){
            prev=cur;
            cur=cur.next;
        }
        prev.next=null;
        return cur.val;
    }

    static int peek(){
        if(isEmpty()){
            System.out.println("Empty");
            return -1;
        }
        Node cur=head;
        Node prev=null;
        while(cur.next!=null){
            prev=cur;
            cur=cur.next;
        }
        return cur.val;
    }
    static void display(){
        if(isEmpty()){
            System.out.println("Empty");
            return ;
        }
        Node temp = head;
        while(temp != null){
            System.out.print("["+temp.val+" "+temp.priority+"]->");
            temp = temp.next;
        }
        System.out.println("\n");
    }
    public static void main(String[] args) {
        int v,p,c;
        Scanner sc = new Scanner(System.in);
        while(true){
            c = sc.nextInt();
            switch(c){
                case 1 :
                    v = sc.nextInt();
                    p = sc.nextInt();
                    enqueue(v,p);
                    break;
                case 2 :
                    System.out.println(dequeue());
                    break;
                case 3 :
                    System.out.println(peek());
                    break;
                case 4 :
                    display();
                    break;
                case 5 :
                    return ;
            }
        }
    }
}
