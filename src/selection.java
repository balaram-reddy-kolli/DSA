import java.util.*;
import java.lang.*;

public class selection{
    public static void main(String[] args){
        int[] a=new int[]{4,3,2,1};
        int s=a.length;
        sort(a);
        System.out.print(Arrays.toString(a));

    }

    public static void insertion(int[] a){
        for(int i=0;i<a.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(a[j]<a[j-1]){
                    swap(a,j,j-1);
                }
                else{
                    break;
                }
            }
        }
    }
    public static void sort(int[] a){
        int s=a.length;
        for(int i=0;i<s;i++){
            int last=s-i-1;
            int max=getMax(a,0,last);
            swap(a,max,last);
        }
    }
    public static int getMax(int[] a,int s,int last){
        int m=0;
        for(int i=s;i<=last;i++){
            if(a[m]<a[i]){
                m=i;
            }
        }
        return m;
    }
    public static void swap(int[] a,int n,int m){
        int t=a[n];
        a[n]=a[m];
        a[m]=t;
    }
}