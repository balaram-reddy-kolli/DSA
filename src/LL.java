public class LL {
    private Node head;
    private Node tail;
    private int size;

    public LL(){
        this.size=0;
    }
    public void insertFirst(int val){
        Node node=new Node(val);
        node.next=head;
        head=node;

        if(tail==null){
            tail=head;
        }
        size+=1;
    }
    public void insertLast(int val){
        if(tail==null){
            insertFirst(val);
            return;

        }
        Node node=new Node(val);
        tail.next=node;
        tail=node;
        size++;
    }
    public void insert(int val,int index){
        if(size==0){
            insertFirst(val);
            return;
        }
        if(index == size){
            insertLast(val);
            return ;
        }

        Node temp=head;
        for(int i=1;i<index;i++){
            temp=temp.next;
        }
        Node node =new Node(val,temp.next);
        temp.next=node;

        size++;
    }
    public void insertRec(int val,int index){
        head=insertRec(val,index,head);
    }
    public Node insertRec(int val,int index,Node node){
        if(index == 0){
            Node temp=new Node(val,node);
            size++;
            return temp;
        }
        node.next=insertRec(val,index-1,node.next);
        return node;
    }
    public int deleteLast(){
        if(size<=1){
            return deleteFirst();
        }
        Node secondLast=get(size-2);
        int val=tail.value;
        tail = secondLast;
        tail.next=null;
        return val;
    }
    public int delete(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        Node prev=get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;

        return val;
    }
    public Node middleNode(Node head){
        Node node1=head;
        Node node2=head;
        while(node2!=null && node2.next != null){
            node1=node1.next;
            node2=node2.next.next;
        }
        return node1;
    }
    public Node find(int val){
        Node node=head;
        while(node!=null){
            if(node.value==val){
                return node;
            }
            node=node.next;
        }
        return null;
    }
    public Node get(int index){
        Node node=head;
        for(int i=0;i<index;i++){
            node=node.next;
        }
        return node;

    }
    public int deleteFirst(){
        int val=head.value;
        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
        return val;
    }
    public void display(){
        Node temp=head;
        while(temp != null){
            System.out.print(temp.value+"->");
            temp=temp.next;
        }
        System.out.println("END");
    }
    public void duplicates(){
        Node node=head;
        while(node != null && node.next != null){
            if(node.value == node.next.value){
                node.next=node.next.next;
                size--;
            }
            else{
                node=node.next;
            }
        }
        tail=node;
        tail.next=null;

    }
    public static LL merge (LL first,LL second){
        LL ans=new LL();
        Node f=first.head;
        Node s=second.head;
        while(f!= null && s != null){
            if(f.value<s.value){
                ans.insertLast(f.value);
                f=f.next;
            }else{
                ans.insertLast(s.value);
                s=s.next;
            }
        }
        while(f!= null){
            ans.insertLast(f.value);
            f=f.next;
        }
        while(s != null){
            ans.insertLast(s.value);
            s=s.next;
        }
        return ans;
    }

    private class Node {
        private int value;
        private Node next;


        public Node(int value){
            this.value=value;
        }
        public Node(int value ,Node next){
            this.value=value;
            this.next=next;
        }

    }
    public void bubbleSort(){
        bubbleSort(size-1,0);
    }
    private void bubbleSort(int r,int c){
        if(r==0){
            return;
        }
        if(c<r){
            Node f=get(c);
            Node s=get(c+1);
            if(f.value>s.value) {
                if (f == head) {
                    head = s;
                    f.next = s.next;
                    s.next = f;
                } else if (s == tail) {
                    Node p = get(c - 1);
                    p.next = s;
                    tail = f;
                    s.next = tail;
                    f.next = null;
                } else {
                    Node p = get(c - 1);
                    p.next = s;
                    f.next = s.next;
                    s.next = f;
                }
                bubbleSort(r, c + 1);
            }
        }else{
            bubbleSort(r-1,0);
        }
    }
    public void reverse(Node node){
        if(node==tail){
            head=tail;
            return ;
        }
        reverse(node.next);
        tail.next=node;
        tail=node;
        tail.next=null;
    }
    public Node inReverse(Node head){
        if(head==null){
            return head;
        }
        Node prev=null;
        Node pres=head;
        Node next=head.next;
        while(pres != null){
            pres.next=prev;
            prev=pres;
            pres=next;
            if(next != null) {
                next = next.next;
            }
        }
        return prev;
    }
    public Node reverseBetween(Node head,int l,int r){
        if(l==r){
            return head;
        }
        Node prev=null;
        Node cur=head;
        for(int i=0;cur != null && i<l-1;i++){
            prev=cur;
            cur=cur.next;;
        }
        Node last=prev;
        Node newEnd=cur;
        Node next=cur.next;
        for(int i=0;cur != null && i<r-l+1;i++){
            cur.next=prev;
            prev=cur;
            cur=next;
            if(next!=null){
                next=next.next;
            }
        }
        if(last !=null){
            last.next=prev;
        }else{
            head=prev;
        }
        newEnd.next=cur;
        return head;
    }
    public void reorder(Node head){
        if(head==null || head.next==null){
            return;
        }
        Node mid = middleNode(head);

        Node hs=inReverse(mid);
        Node hf=head;
        while(hf != null && hs != null){
            Node temp=hf.next;
            hf.next=hs;
            hf=temp;

            Node temp1=hs.next;
            hs.next=hf;
            hs=temp1;
        }
        if(hf!= null){
            hf.next=null;
        }
    }
    public boolean palindrome(Node head){
        Node mid=middleNode(head);
        Node headSecond=inReverse(mid);
        Node reverseHead=headSecond;

        while(head != null && headSecond != null){
            if(head.value != headSecond.value){
                break;
            }
            head=head.next;
            headSecond=headSecond.next;
        }
        inReverse(reverseHead);
        return head == null || headSecond == null;
    }
    public static void main(String[] args){
        LL l1=new LL();
        LL l=new LL();
        LL ans=new LL();
        l1.insertLast(1);
        l1.insertLast(3);
        l.insertLast(2);
        l.insertLast(4);
        ans=LL.merge(l,l1);
        ans.display();
        LL list=new LL();
        for(int i=7;i>0;i--){
            list.insertLast(i);
        }
        list.bubbleSort();
        list.display();
    }

}
