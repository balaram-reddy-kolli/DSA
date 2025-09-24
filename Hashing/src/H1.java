import java.util.*;
public class H1 {
    public static void main(String[] args) {
        System.out.println(func("eee","ee",new int[]{0}));

    }
    public static int func(String s, String p, int[] t) {
        int n=s.length();
        int m=p.length();
        int[][] dp=new int[n+1][m+1];
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==p.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        System.out.println(Arrays.deepToString(dp));
        HashSet<Integer> h = new HashSet<>();
        HashSet<Integer> left = new HashSet<>();
        int res=0;
        for(int idx : t){
            h.add(idx);
        }
        int i=n,j=m;
        while(i>0 && j>0){
            System.out.println(i+" "+j);
            if(s.charAt(i-1)==p.charAt(j-1) && dp[i-1][j]==dp[i][j]){
                if(h.contains(i-1)) res++;
                else{
                    left.add(j);
                }
                i--;
            }
            else if(s.charAt(i-1)==p.charAt(j-1) && dp[i-1][j] != dp[i][j]){
                if(left.contains(j) && h.contains(i-1)){
                    res++;
                }
                i--;
                j--;
            }
            else{
                if(h.contains(i-1)) res++;
                i--;
            }
        }
        while(i>0){
            if(h.contains(i-1)) res++;
            i--;
        }
        return res;
    }
}
