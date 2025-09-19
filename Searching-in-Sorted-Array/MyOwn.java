public class MyOwn {
      public static void main(String[] args) {
        int[] nums={10,9,8,7,6,5,4,3,2,1,11,12,20,30,80,55};
        int[] sortedArray=InsertionSorting(nums);
        for(int i:sortedArray){
            System.out.print(i+" ");
        }
         System.out.println("");
    }
    public static int[] InsertionSorting(int [] nums){
        for (int i=1;i<=nums.length-1;i++){
            int j=i-1;
            int temp=nums[i];
            while (j>=0 && nums[j]>temp) {
                nums[j+1]=nums[j];
                j--;
            }
            nums[j+1]=temp;
        }
        return nums;
    }
}
