import  java.util.*;
public class SQRTDEC {
    public static void main(String[] args) {
        int[] a={1,3,5,2,7,6,3,1,4,8};
        int n=a.length;
        int sqrt = (int)Math.sqrt(n);

        int[] blocks=new int[sqrt+1];
        int bid=-1;
        int sum=0;
        for(int i=0;i<n;i++){
            if(i%sqrt==0){
                bid++;
            }
            blocks[bid]+=a[i];
        }
        System.out.println(query(blocks,a,2,7,3));
    }
    public static int query(int[] blocks,int[] a,int l,int r,int sqrt){
        int ans =0;
        while(l%sqrt !=0 && l<r && l!=0){
            ans+=a[l];
            l++;
        }
        while(l+sqrt<= r){
            ans+=blocks[l/sqrt];
            l+=sqrt;
        }
        while(l<=r){
            ans+=a[l];
            l++;
        }
        return ans;
    }
    public void update(int[] blocks,int[] a,int i,int val,int sqrt){
        int bid=i/sqrt;
        blocks[bid]+=(val-a[i]);
        a[i]=val;
    }
}
