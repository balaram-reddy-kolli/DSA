public class KMP {
    public static void ComputePrefix(int[] lps,String p){
        int m=p.length();
        lps[0]=0;
        int i=1,len=0;
        while(i<m){
            if(p.charAt(i)==p.charAt(len)){
                len++;
                lps[i]=len;
                i++;

            }
            else{
                if(len!=0) {
                    len = lps[len - 1];
                }
                else{
                    lps[i]=len;
                    i++;
                }
            }
        }

    }
    public static void kmpAlgo(String t,String p){
        int n=t.length();
        int m=p.length();
        int[] lps = new int[m];
        ComputePrefix(lps,p);
        int i=0,j=0;
        while((n-i)>=(m-j)){
            if(p.charAt(j)==t.charAt(i)){
                j++;
                i++;
            }
            if(j==m){
                System.out.println("Pattern at "+(i-j));
                j=lps[j-1];

            }
            else if(i<n && p.charAt(j)!=t.charAt(i)){
                if(j!=0){
                    j=lps[j-1];
                }
                else{
                    i=i+1;
                }
            }
        }
    }
    public static void main(String[] args) {
        String a="hello";
        String b="ll";
        kmpAlgo(a,b);
    }
}
