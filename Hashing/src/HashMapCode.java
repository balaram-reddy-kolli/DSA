import java.util.*;
public class HashMapCode {
    static class HashMap<k,v>{
        private class Node {
            k key;
            v value;

            public Node(k key, v value) {
                this.key = key;
                this.value = value;
            }
        }
        private int n;//nodes
        private int N;//buckets
        private LinkedList<Node> buckets[];

        @SuppressWarnings("unchecked")

        public HashMap() {
            this.n = 4;
            this.N = 4;
            this.buckets = new LinkedList[4];
            for(int i=0;i<4;i++){
                this.buckets[i]=new LinkedList<>();
            }

        }
        private int hashFunction(k key){
            int bi=key.hashCode();
            return Math.abs(bi)%N;
        }
        private int searchInLL(k key,int bi){
            LinkedList<Node> ll = buckets[bi];
            for(int i=0;i<ll.size();i++){
                if(ll.get(i).key==key){
                    return i;//di
                }
            }
            return -1;
        }
        @SuppressWarnings("unckecked")
        public void rehash(){
            LinkedList<Node> oldbuckets[]=buckets;
            buckets=new LinkedList[2*N];
            N=2*N;
            for(int i=0;i<N;i++){
                buckets[i]=new LinkedList<>();
            }
            for(int i=0;i<oldbuckets.length;i++){
                LinkedList<Node> ll=buckets[i];
                for(int j=0;i<ll.size();j++){
                    Node n=ll.get(i);
                    put(n.key,n.value);
                }
            }
        }
        public void put(k key,v value){
            int bi=hashFunction(key);
            int di=searchInLL(key,bi);
            if(di==-1){
                buckets[bi].add(new Node(key,value));
                n++;
            }else{
                Node n=buckets[bi].get(di);
                n.value=value;

            }
            double lambda=(double)n/N;
            if(lambda>2.0){
                rehash();
            }

        }
        public boolean containsKey(k key){
            int bi=hashFunction(key);
            int di=searchInLL(key,bi);
            if(di==-1){
                return false;
            }else{
                return true;

            }
        }
        public v get(k key){
            int bi=hashFunction(key);
            int di=searchInLL(key,bi);
            if(di==-1){
                return null;
            }else{
                Node n=buckets[bi].get(di);
                return n.value;

            }

        }
        public v remove(k key){
            int bi=hashFunction(key);
            int di=searchInLL(key,bi);
            if(di==-1){
                return null;
            }else{
                Node node=buckets[bi].remove(di);
                n--;
                return node.value;

            }
        }
        public boolean isEmpty(){
            return n==0;
        }
        public ArrayList<k> keySet(){
            ArrayList<k> keys=new ArrayList<>();
            for(int i=0;i<buckets.length;i++){
                LinkedList<Node> ll=buckets[i];
                for(int j=0;j<ll.size();j++){
                    Node n=ll.get(j);
                    keys.add(n.key);
                }
            }
            return keys;
        }

    }
    public static void main(String[] args) {
        HashMap<String ,Integer> h=new HashMap<>();
        h.put("India",140);
        h.put("Usa",40);

        ArrayList<String> a=h.keySet();
        for(int i=0;i<a.size();i++){
            System.out.println(a.get(i)+" "+h.get(a.get(i)));
        }
        h.remove("India");
        System.out.println(h.get("India"));
    }
}
