import java.util.*;
class AVL {
    public class Node {
        private int value;
        private int height;
        private Node left;
        private Node right;

        public Node(int value) {
            this.value = value;
        }
        public int getValue(){
            return value;
        }
    }
    private Node root;

    public AVL(){

    }
    public int height(){
        return height(root);
    }
    public int height(Node node){
        if(node == null){
            return -1;
        }
        return node.height;
    }
    public boolean isEmpty(){
        return root == null;
    }
    public void insert(int value){
        root = insert(value,root);
    }
    private Node insert(int value,Node node){
        if(node == null){
            node = new Node(value);
            return node;
        }
        if(value < node.value){
            node.left = insert(value,node.left);
        }
        if(value > node.value){
            node.right = insert(value,node.right);
        }
        node.height=Math.max(height(node.left),height(node.right))+1;

        return rotate(node);
    }
    public Node rotate(Node node){
        if(height(node.left)-height(node.right) > 1){
            if(height(node.left.left)-height(node.left.right) > 0){
                return rightRotate(node);
            }
            if(height(node.left.left)-height(node.left.right) < 0){
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
        }
        if(height(node.left)-height(node.right) < -1){
            if(height(node.right.left)-height(node.right.right) < 0){
                return leftRotate(node);
            }
            if(height(node.right.left)-height(node.right.right) > 0){
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }
        }
        return node;
    }
    public Node leftRotate(Node c){
        Node p=c.right;
        Node t = p.left;
        p.left=c;
        c.right=t;


        p.height = Math.max(height(p.left),height(p.right))+1;
        c.height = Math.max(height(c.left),height(c.right))+1;
        return p;
    }
    public Node rightRotate(Node p){
        Node c=p.left;
        Node t = c.right;
        c.right=p;
        p.left=t;
        p.height = Math.max(height(p.left),height(p.right))+1;
        c.height = Math.max(height(c.left),height(c.right))+1;
        return p;

    }
    public void display(){
        display(this.root,"Root node : ");
    }
    private void display(Node node,String details){
        if(node == null){
            return;
        }
        System.out.println(details + node.getValue());

        display(node.left,"Left child of "+node.value+" : ");
        display(node.right,"Right child of "+node.value+" : ");
    }
    public void populate(int[] nums){
        for(int i=0;i<nums.length;i++){
            insert(nums[i]);
        }
    }
    public void populateSorted(int[] nums){
        populateSorted(nums,0,nums.length);
    }
    private void populateSorted(int[] nums,int s,int e){
        if(s>=e){
            return;
        }
        int m=s+(e-s)/2;
        insert(nums[m]);
        populateSorted(nums,s,m);
        populateSorted(nums,m+1,e);
    }


    public boolean balanced(){
        return balanced(root);
    }
    public boolean balanced(Node node){
        if(node == null){
            return true;
        }
        return Math.abs(height(node.left)-height(node.right)) <=1 && balanced(node.left) && balanced(node.right);
    }

    public void preOrder(){
        preOrder(root);
    }
    public void preOrder(Node node){
        if(node == null){
            return ;
        }
        System.out.println(node.value);
        preOrder(node.left);
        preOrder(node.right);
    }
    public void inOrder(){
        inOrder(root);
    }
    public void inOrder(Node node){
        if(node == null){
            return ;
        }
        inOrder(node.left);
        System.out.println(node.value);
        inOrder(node.right);
    }

    public void postOrder(){
        postOrder(root);
    }
    public void postOrder(Node node){
        if(node == null){
            return ;
        }
        postOrder(node.left);
        postOrder(node.right);
        System.out.println(node.value);
    }
    public void levelOrder(Node root){
        if(root == null){
            return ;
        }
        Queue<Node> a=new LinkedList<>();
        a.add(root);
        a.add(null);
        while(!a.isEmpty()){
            Node cur=a.remove();
            if(cur == null){
                System.out.println();
                if (a.isEmpty()) {
                    break;
                }else {
                    a.add(null);
                }
            }else{
                System.out.print(cur.value+" ");
                if(cur.left != null){
                    a.add(cur.left);
                }
                if(cur.right != null){
                    a.add(cur.right);
                }
            }
        }
    }
    public void dfs(){
        dfs(root);
    }
    public void dfs(Node root){
        if(root == null){
            return ;
        }
        Stack<Node> a = new Stack<>();
        a.push(root);
        while(!a.isEmpty()){
            Node node = a.pop();
            System.out.println(node.value);
            if(node.left != null){
                a.push(node.left);
            }
            if(node.right != null){
                a.push(node.right);
            }
        }
    }

    public void delete(int val){
        root=delete(root,val);
    }
    public Node delete(Node root,int val){
        if(root==null){
            return root;
        }
        if(root.value>val){
            root.left= delete(root.left,val);
        }
        else if(root.value<val){
            root.right=delete(root.right,val);
        }
        else{
            if(root.left==null && root.right==null){
                return null;
            }
            else if(root.left==null){
                return root.right;
            }
            else if(root.right==null){
                return root.left;
            }
            else{
                Node IS = inorderSuccessor(root.right);
                root.value=IS.value;
                root.right=delete(root.right,IS.value);
            }
        }
        return root;
    }
    public Node inorderSuccessor(Node root){
        while(root.left != null){
            root=root.left;
        }
        return root;
    }

}
