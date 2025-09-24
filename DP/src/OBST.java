import java.util.*;
public class OBST {
    /*TC = O(n^2)*/
    public static int minCost(int[] freq,int i,int j,int[][] dp){
        if(i<0 || j<0 || i>=freq.length || j>=freq.length) return 0;
        if(dp[i][j]!=0) return dp[i][j];

        int sum =0;
        for(int k=i;k<=j;k++){
            sum+=freq[k];
        }
        int min=Integer.MAX_VALUE;
        for(int r=i;r<=j;r++){
            int c = minCost(freq,i,r-1,dp)+minCost(freq,r+1,j,dp);
            c+=sum;
            if(c<min){
                min=c;
                dp[i][j]=min;
            }
        }
        return dp[i][j];
    }
    public static void main(String[] args) {
        int[] freq = {10,20,30};
        int n=freq.length;
        int[][] dp = new int[n][n];
        for(int i=0;i<n;i++){
            dp[i][i]=freq[i];
        }
        for(int i=0;i<n;i++){
            System.out.println(Arrays.toString(dp[i]));
        }
        System.out.println("Minimum cost is "+minCost(freq,0,n-1,dp));
    }
}
