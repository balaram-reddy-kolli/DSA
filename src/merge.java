import java.util.*;
public class merge {
    public static void main(String[] args) {
        int[] a=new int[]{4,3,2,1};
        mergeSort(a,0,a.length);
        System.out.println(Arrays.toString(a));
    }
    public static void mergeSort(int[] a,int s,int e){
        if(e-s==1){
            return ;
        }
        int mid=(s+e)/2;
        mergeSort(a,s,mid);
        mergeSort(a,mid,e);

        merge(a,s,mid,e);
    }
    public static void merge(int[] a,int s,int mid,int e){
        int i=s;
        int j=mid;
        int k=0;
        int[] b=new int[e-s];
        while(i<mid && j<e){
            if(a[i]>a[j]){
                b[k]=a[j];
                j++;
            }
            else{
                b[k]=a[i];
                i++;
            }
            k++;
        }
        while(i<mid){
            b[k]=a[i];
            i++;
            k++;
        }
        while(j<e){
            b[k]=a[j];
            j++;
            k++;
        }
        for(int l=0;l<e-s;l++){
            a[s+l]=b[l];
        }
    }
}