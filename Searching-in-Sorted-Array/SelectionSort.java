public class SelectionSort{
    public static void main(String[] args) {
        int[] nums={15,18,23,19,10,9,8,7,6,5,4,3,2,1,30,40,50,60,100};
        int[] sortedArray=SelectionSorting(nums);
        for(int i:sortedArray){
            System.out.print(i+" ");
        }
         System.out.println("");

    }
    public static int[] SelectionSorting(int[] nums){
        for(int i=0;i<nums.length-1;i++){
        int small=nums[i];
        int index=i;
        for(int j=i+1;j<nums.length;j++){
        if(nums[j]<small){
            small=nums[j];
            index=j;
        }
        }
        nums[index]=nums[i];
        nums[i] = small;
        }
        return nums;
    }
}
