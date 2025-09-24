import java.util.*;
class node{
    int i,h;
    long t,tt;
    node(int i,int h,long t,long tt){
        this.i=i;
        this.h=h;
        this.t=t;
        this.tt=tt;
    }
}
public class c {

    public static void main(String[] args) {
        String[] a={"leet","code","leetcode"};
        System.out.println(m("leetscode",a));
    }
    static HashSet<String> h ;
    public static int m(String s, String[] dictionary) {
        h=new HashSet<>();
        for(String w : dictionary) h.add(w);
        int n=s.length();
        int[][] dp = new int[n][n];
        for(int[] a : dp)Arrays.fill(a,-1);
        helper(s,0,0,n,dp);
        System.out.println(Arrays.deepToString(dp));
        return dp[0][0];
    }
    public static int helper(String s ,int i,int j,int n,int[][] dp){
        if(j==n){
            if(i==n) return 0;
            if(h.contains(s.substring(i,j))) return 0;
            return j-i;
        }
        if(dp[i][j] != -1) return dp[i][j];
        int notTake=j-i+1 + helper(s,j+1,j+1,n,dp);
        int take=0;
        if(h.contains(s.substring(i,j+1))){
            take=helper(s,j+1,j+1,n,dp);
        }
        else{
            take=helper(s,i,j+1,n,dp);
        }
        return dp[i][j]=Math.min(take,notTake);
    }
}
