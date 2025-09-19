public class QuickSort{
    public static void main(String[] args) {
        int [] arr={8,5,4,2,1,0,10,7,6};
        quickSorting(arr,0,(arr.length-1));
       for (int i:arr){
        System.out.print(i+" ");
       }
    }

    private static void quickSorting(int[] arr, int low, int high) {
      if(low<high)
     { 
       int pivot=partition(arr, low, high);
       quickSorting(arr, low, pivot-1);
       quickSorting(arr, pivot+1, high);
     } 
    }

    private static int partition(int[] arr, int low, int high) {
       int pi=arr[high];
       int i=low-1;
       for (int j=low;j<high;j++){
         if (arr[j]<pi){
            i++;
            int temp=arr[j];
            arr[j]=arr[i];
            arr[i]=temp;
         }
       }
        int temp=arr[high];
        arr[high]=arr[i+1];
        arr[i+1]=temp;
        return i+1;
    }
}