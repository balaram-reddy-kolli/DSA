import java.util.*;
public class kolli{
    public static void main(String[] args) {

    }
    public ListNode rotateRight(ListNode head,int k){
        if(k==0 || head==null || head.next==null){
            return head;
        }
        ListNode last=head;
        int l=1;
        while(last.next!=null){
            last=last.next;
            l++;
        }
        last.next=head;
        int r=k%l;
        ListNode cur=head;
        for(int i=0;cur != null && i<l-r-1;i++){
            cur=cur.next;
        }
        head=cur.next;
        cur.next=null;
        return head;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode node=head;
        int l=1;
        while(node.next!=null){
            node=node.next;
            l++;
        }
        ListNode prev=null;
        ListNode cur=head;
        ListNode next=head.next;
        ListNode newStart=null;
        int s=0;
        while(cur != null && l-s>=k){
            ListNode newEnd=cur;
            for(int i=0;cur != null && i<k;i++){
                cur.next=prev;
                prev=cur;
                cur=next;
                if(next!=null){
                    next=next.next;
                }
                s++;
            }
            if(newStart != null){
                newStart.next=prev;
            }else{
                head=prev;
            }
            newStart=newEnd;
            newEnd.next=cur;
            prev=null;
        }
        return head;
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