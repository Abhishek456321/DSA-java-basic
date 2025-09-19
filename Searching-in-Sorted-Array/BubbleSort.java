public class BubbleSort {
    public static void main(String[] args) {
        int [] nums={20,19,18,17,16,15,14,13,12,11,10,9,8,7,6,5,4,3,2,1};
        int [] sortedArray=BubbleSorting(nums);

        for (int i:sortedArray){
            System.out.println(i);
        }

     }
     public static int[] BubbleSorting(int[] nums) {
        for (int i=1;i<=(nums.length-1);i++){
            for(int j=0;j<nums.length-i;j++){
              if (nums[j]>nums[j+1]){
                int larg=nums[j];
                int small=nums[j+1];
                nums[j+1]=larg;
                nums[j]=small;
              }
            }
        }
        return nums;
     }
}