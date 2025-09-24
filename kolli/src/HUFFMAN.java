import java.util.*;
public class HUFFMAN {
    static HashMap<Character,String> codes = new HashMap<>();
    static PriorityQueue<HuffMan> q = new PriorityQueue<>( new MyComparator());
    static class HuffMan{
        int f;
        char c;

        HuffMan left;
        HuffMan right;
        public HuffMan(int f,char c){
            this.f=f;
            this.c=c;
        }
    }
    static class MyComparator implements Comparator<HuffMan>{
        public  int compare(HuffMan a,HuffMan b){
            return a.f-b.f;
        }
    }
        public static void  preorder(HuffMan h,String s){
            if(h==null){
                return ;
            }
            if(h.c!='-'){
                codes.put(h.c,s);
            }
            else {
                preorder(h.left, s + "0");
                preorder(h.right, s + "1");
            }
        }
        public static void huffmanCodes(String S, int f[], int N) {

            for (int i = 0; i < N; i++) {
                HuffMan h = new HuffMan(f[i], S.charAt(i));
                q.add(h);
            }
            HuffMan root = null;
            while (q.size() > 1) {
                HuffMan a = q.poll();
                HuffMan b = q.poll();
                if (a.f > b.f) {
                    HuffMan t = a;
                    a = b;
                    b = t;
                }
                HuffMan h = new HuffMan(a.f + b.f, '-');
                root = h;
                h.left = a;
                h.right = b;
                q.add(h);

            }
            preorder(root, "");


        }
    public static String huffmanDecodes(HuffMan root,String s){
        String ans = "";
        HuffMan cur = root;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0'){
                cur = cur.left;
            }
            else {
                cur = cur.right;
            }
            if(cur.left==null && cur.right==null){
                ans+=cur.c;
                cur = root;
            }

        }
        return ans;

    }

    public static void main(String[] args) {
        String s="abcdef";
        int[] f={5, 9, 12, 13, 16, 45};
        int n=6;
        huffmanCodes(s,f,n);
        String encoded = "";
        for(char ch : s.toCharArray()){
            encoded += codes.get(ch);
        }
        System.out.println(huffmanDecodes(q.peek(),encoded));
    }
}
