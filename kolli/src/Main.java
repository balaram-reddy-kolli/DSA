import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        String s=sc.next();
        int i=0;
        List<List<Character>> l = new ArrayList<>();

        while(i<s.length()){
            List<Character> a=new ArrayList<>();
            for(int j=i;j<i+n && i<s.length();j++){
                a.add(s.charAt(j));
            }
            i=i+n;
            if(!a.isEmpty())
                l.add(a);
            a=new ArrayList<>();
            int j=0;
            if(i+n-1>=s.length()){
                j=s.length()-1;
            }
            else{
                j=i+n-1;
            }
            for(j=j;j>=i;j--){
                a.add(s.charAt(j));
            }
            if(!a.isEmpty())
                l.add(a);
            i+=5;
        }
        System.out.println(l);
        for(i=0;i<n;i++){
            for(int j=0;j<l.size();j++){
                System.out.print(l.get(j).get(i));
            }
        }

    }
}