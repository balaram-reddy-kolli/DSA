import java.util.*;
public class cycle {
    public static void main(String[] args){
    int[] a=new int[]{8,7,3,5,3,6,1,4};
    sort(a);
    System.out.print(Arrays.toString(a));
    }
    public static void sort(int[] a){
        int i=0;

        while(i<a.length){
            int correct=a[i]-1;
            if (a[i] <= a.length && a[i] != a[correct]) {
                swap(a, i, correct);
            } else {
                i++;
            }
        }
    }
    public static void swap(int[] a,int n,int m){
        int t=a[n];
        a[n]=a[m];
        a[m]=t;
    }
}
