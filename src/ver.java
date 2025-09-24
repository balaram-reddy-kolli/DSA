import java.util.*;
public class ver{
   public static void main(String[] args) {
      int[] a=new int[]{4,3,2,1,5,6};
      quickSort(a,0,a.length-1);
      System.out.println(Arrays.toString(a));
   }
   public static void quickSort(int[] a,int lb,int ub){
      if(lb>=ub){
         return ;
      }
      int s=lb;
      int e=ub;
      int m=s+(e-s)/2;
      int p=a[m];
      while(s<=e){
         while(a[s]<p){
            s++;
         }
         while(a[e]>p){
            e--;
         }
         if(s<=e){
            int t=a[s];
            a[s]=a[e];
            a[e]=t;
            s++;
            e--;
         }
      }
      quickSort(a,lb,e);
      quickSort(a,s,ub);
   }
}