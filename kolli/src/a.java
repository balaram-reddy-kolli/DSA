import java.io.IOException;
import java.util.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
/*import java.io.BufferedReader;
import java.io.InputStreamReader;*/
import java.io.*;
public class a{
    public static void main(String[] args) throws IOException {
//        System.out.printf("%.2f\n", 1.2358);
//        System.out.println("abcxyz".indexOf("xyz"));
//        System.out.println((char)Math.min('a', 'b'));
//        System.out.println(Integer.toBinaryString(24));
//        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
//        StringTokenizer s = new StringTokenizer(r.readLine());
//        System.out.println(s.nextToken());
        int[] a ={94 ,-33 ,-13, 40 ,-82, 94 ,-33 ,-13 ,40 ,-82};
        System.out.println(h(a, 52));
    }
    public static int h(int[] arr, int k) {
        // code here
        int n=arr.length,sum=0,res=0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<n;i++){
            sum+=arr[i];
            //System.out.print(sum+" ");
            if(map.containsKey(sum-k)){
                res = Math.max(i-map.get(sum-k),res);
            }
            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        return res;
    }
}