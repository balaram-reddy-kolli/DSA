import java.util.*;
public class meg{
    public static void main(String[] args) {

    }
    public ListNode sortList(ListNode head){
        ListNode mid = getMid(head);
        ListNode left=sortList(head);
        ListNode right=sortList(mid);

        return merge(left,right);
    }
    public ListNode getMid(ListNode head){
        ListNode midPrev=null;
        while(head !=null && head.next !=null){
            midPrev=(midPrev==null) ? (head) : (midPrev.next);
            head=head.next.next;
        }
        ListNode mid=midPrev.next;
        midPrev.next=null;
        return mid;
    }
    public ListNode merge(ListNode node1,ListNode node2){
        ListNode head =new ListNode();
        ListNode tail=head;
        while(node1 != null && node2!=null){
            if(node1.val<node2.val){
                tail.next=node1;
                node1=node1.next;
                tail=tail.next;
            }else{
                tail.next=node2;
                node2=node2.next;
                tail=tail.next;
            }
        }
        tail.next=(node1 != null) ? (node1) : (node2);
        return head.next;
    }
    class ListNode {
        int val;
        ListNode next;

        ListNode() {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

}
