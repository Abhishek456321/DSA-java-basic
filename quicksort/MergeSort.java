public class MergeSort {
    public static void main(String[] args) {
        int[] arr={944,8,74,6,54444,444,3,2,1};
        MergeSorting(arr,0,arr.length-1);
        for (int i:arr){
            System.out.print(i+" ");
        }
        System.out.println("");
    }

    private static void MergeSorting(int[] arr, int l, int r) {
        if (l<r)
        {
           int mid=(l+r)/2;
           MergeSorting(arr, l, mid);   
           MergeSorting(arr,mid+1,r); 
           merge(arr,l,mid,r);
        }
       }
    
    private static void merge(int[] arr,int l,int mid,int r) {
       int[] larr=new int[mid-l+1];
       int[] rarr=new int[r-mid];
       for (int x=0;x<larr.length;x++){
        larr[x]=arr[l+x];
       }
       for (int x=0;x<rarr.length;x++){
        rarr[x]=arr[mid+1+x];
       }
       int i=0;
       int j=0;
       int k=l;
       while((i<larr.length)&&(j<rarr.length)){
        if(larr[i]<rarr[j]){
            arr[k]=larr[i];
            k++;
            i++;
        }
        else{
            arr[k]=rarr[j];
            k++;
            j++;
        }
       }
       while(i<larr.length){
        arr[k]=larr[i];
            k++;
            i++;
       }
       while(j<rarr.length){
        arr[k]=larr[j];
            k++;
            j++;
       }
    }
}
