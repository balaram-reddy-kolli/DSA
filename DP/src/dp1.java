import java.util.*;
public class dp1 {
    /*Memoization*/
    public static int f(int n,int[] dp){
        if(n<=1){
            return 1;
        }
        if(dp[n]!=-1) return dp[n];
        dp[n]=f(n-1,dp)+f(n-2,dp);
        return dp[n];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] dp=new int[n+1];
        /*Arrays.fill(dp,-1);
        System.out.println(f(n,dp));*/


        /*tabulation*/
        /*dp[0]=0;
        dp[1]=1;
        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        System.out.println(dp[n]);*/

        /*space optimization*/
        int prev1=0;
        int prev2=1;
        int cur=0;
        for(int i=2;i<=n;i++){
            cur=prev1+prev2;
            prev1=prev2;
            prev2=cur;
        }
        System.out.println(prev2);
    }
}
