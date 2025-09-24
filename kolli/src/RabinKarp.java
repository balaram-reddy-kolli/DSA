public class RabinKarp {
    public static void search(String t,String p){
        int n=t.length(),m=p.length();
        int q=101;//prime number
        int d=256;// alphabets count
        int h=1;
        for(int i=1;i<m;i++){
            h=(h*d) % q;
        }

        int s1=0,s2=0;
        for(int i=0;i<m;i++){
            s1=(s1*d+p.charAt(i)) % q;
            s2=(s2*d+t.charAt(i)) % q;
        }

        for(int i=0;i<=n-m;i++){
            if(s1==s2){
                /*check if just number is equal (suprious) */
                if(p.equals(t.substring(i,i+m))){
                    System.out.println("matches at "+i);
                }
            }
            if(i<n-m){
                s2 = (d*(s2-t.charAt(i)*h)+t.charAt(m+i)) % q;
            }
            if(s2<0){
                s2=(s2+q);
            }
        }
    }
    public static void main(String[] args) {
        String t = "helloolleh";
        String p = "ll";
        search(t,p);
    }
}
