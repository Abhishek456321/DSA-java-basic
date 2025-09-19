
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LinearSearch {

    public static int LinearSearchInSortedArray(List<Integer> nums,int target){
        for(int i=0;i<nums.size();i++){
            if(nums.get(i).equals(target)){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        List<Integer> nums=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10,11));
        int index=LinearSearch.LinearSearchInSortedArray(nums,6);
        System.out.println("Number at index : "+index);
        
    }
}
