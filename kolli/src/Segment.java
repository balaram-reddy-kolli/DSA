public class Segment {
    private static class Node{
        int val;
        int start;
        int end;
        Node left;
        Node right;

        public Node(int val,int start, int end) {
            this.val=val;
            this.start = start;
            this.end = end;
        }
    }
    static Node root;

    public Segment(int[] arr){
        root = constructTree(arr,0,arr.length-1);
    }
    public static Node constructTree(int[] arr,int s,int e){
        if(s==e){
            Node leaf=new Node(arr[s],s,e);
            return leaf;
        }
        int m=s+(e-s)/2;
        Node node = new Node(0,s,e);
        node.left=constructTree(arr,s,m);
        node.right=constructTree(arr,m+1,e);

        node.val=node.left.val+node.right.val;
        return node;
    }
    public static void update(int index,int val){
        root.val=update(root,index,val);
    }
    public static int update(Node node,int index,int val){
        if(node.start<=index && index<=node.end){
            if(index==node.start && index==node.end){
                node.val=val;
                return node.val;
            }else{
                node.val=(update(node.left,index,val)+update(node.right,index,val));
                return node.val;
            }
        }
        return node.val;
    }
    public static void display(){
        display(root);
    }
    public static void display(Node node){
        if(node==null){
            return ;
        }
        if(node.left!=null){
            System.out.print(node.left.val);
        }
        else{
            System.out.print(" ");
        }

        System.out.print(" "+node.val+" ");

        if(node.right!=null){
            System.out.println(node.right.val);
        }
        else{
            System.out.println(" ");
        }


        display(node.left);
        display(node.right);
    }
    public static int query(int s,int e){
        return query(root,s,e);
    }
    public static int query(Node node,int s,int e){
        if(node.start>=s && node.end<=e){
            return node.val;
        }
        else if(node.start>e || node.end<s){
            return 0;
        }
        else{
            return query(node.left,s,e)+query(node.right,s,e);
        }

    }
}
