import java.util.*;
public class trie {
    static class Node{
        Node[] children = new Node[26];
        boolean eow;
        public Node(){
            for(int i=0;i<26;i++){
                children[i]=null;
            }
        }
    }
    public static Node root = new Node();

    public static void insert(String s){
        int level = 0;
        int len = s.length();
        int idx=0;
        Node cur = root;
        for(level=0;level<len;level++){
            idx = s.charAt(level)-'a';
            if(cur.children[idx]==null){
                cur.children[idx]=new Node();
            }
            cur = cur.children[idx];
        }
        cur.eow=true;
    }
    public static boolean search(String key){
        int level = 0,idx=0,len = key.length();
        Node cur = root;
        for(level=0;level<len;level++){
            idx = key.charAt(level)-'a';
            if(cur.children[idx]==null){
                return false;
            }
            cur = cur.children[idx];
        }
        return cur.eow==true;
    }

    public static void main(String[] args) {
//        String[] s = {"i","love","samsung"};
//        for(String word : s){
//            insert(word);
//        }
//        System.out.println(search("i"));
//        System.out.println(wordBreak("ilove"));
//        System.out.println(startsWith("sa"));
//        longestWord(root,new StringBuilder());// with all prefixes
//        System.out.println(ans);
//        buildTrie("apple");
//        System.out.println(countNodes(root));
         String[] arr={"b","ccacc","a"};
        System.out.println(m(arr,"cccaaaacba"));
    }
    public static int m(String[] words, String target) {
        for(String s : words){
            insert(s);
        }
        int ans=1;
        if(root.children[target.charAt(0)-'a']==null) return -1;
        Node c=root;
        int i=0,n=target.length();
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        helper(target,0,dp,root);
        System.out.println(Arrays.toString(dp));
        if(dp[0]<(int)1e9) return dp[0];
        return -1;
    }
    public static int helper(String s,int i,int[] dp,Node cur){
        if(i==s.length()) return 1;
        if(dp[i] != -1 )return dp[i];
        int take = (int)1e9;
        if(cur.children[s.charAt(i)-'a']!=null){
            take=helper(s,i+1,dp,cur.children[s.charAt(i)-'a']);
        }
        int notTake=(int)1e9;
        if(root.children[s.charAt(i)-'a']!=null) {
            notTake = 1+helper(s,i+1,dp,root.children[s.charAt(i)-'a']);
        }
        return dp[i]=Math.min(take,notTake);

    }

    public static boolean wordBreak(String s){
        int len = s.length();
        if(len==0){
            return true;
        }
        for(int i=1;i<=len;i++){
            if(search(s.substring(0,i)) && wordBreak(s.substring(i))){
                return true;
            }
        }
        return false;
    }

    public static boolean startsWith(String s){
        int len = s.length();
        Node cur = root;
        for(int i= 0 ;i<len;i++){
            int idx = s.charAt(i)-'a';
            if(cur.children[idx]==null){
                return false;
            }
            cur = root.children[idx];
        }
        return true;
    }
    /* longest word with all prefixes */
    public static String ans = "";

    public static void longestWord(Node node,StringBuilder s){
        if(node == null){
            return ;
        }
        for(int i=0;i<26;i++){
            if(node.children[i]!=null && node.children[i].eow==true){
                s.append((char)(i+'a'));
                if(s.length()>ans.length()){
                    ans  = s.toString();
                }
                longestWord(node.children[i],s);
                s.deleteCharAt(s.length()-1);
            }
        }
    }
    /* unique substrings  */
    public static void buildTrie(String s){
        /* inserting all suffixes */
        for(int i=0;i<s.length();i++){
            insert(s.substring(i));
        }
    }
    public static int countNodes(Node root){
        int c=0;
        if(root==null){
            return c;
        }
        for(int i = 0;i<26;i++){
            if(root.children[i]!=null){
                c+=countNodes(root.children[i]);
            }
        }
        return c+1;
    }

}
