import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BinarySearch{

     // Recursion method
     //...........
//     public static int BinarySearchInSortedArray( List<Integer> nums,int target,int offset){
//         if (!nums.isEmpty()){
//                 int mid=(0+(nums.size()-1))/2;
//         //  System.out.println(mid);
//         if(nums.get(mid)==target){
//             return offset+mid;
//         }
//         else if(target<nums.get(mid)){
//             List <Integer> slice=nums.subList(0, mid);
//            return BinarySearchInSortedArray(slice, target,offset);
//         }
//         else{
//             List <Integer> slice=nums.subList(mid+1,(nums.size()));
//            return BinarySearchInSortedArray(slice,target,offset+mid+1);
//         }
//         }
//     else {
//         return -1;
//     }  
//     }
// public static void main(String[] args) {
//     List<Integer> nums=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10,11));
//     int index=BinarySearch.BinarySearchInSortedArray(nums, 10,0);
//     System.out.println(index);
// }

//  index method
// ...............

    public static int BinarySearchInSortedArray( List<Integer> nums,int target){
    int low=0;
    int high =nums.size()-1;
    while (low<=high) {
    int mid=low+(high-low)/2;
    if (nums.get(mid)==target){
        return mid;
    } 
    else if (target<nums.get(mid)){
        high=mid-1;
    } 
    else{
        low=mid+1;
    }
  }
  return -1;
    }
public static void main(String[] args) {
    List<Integer> nums=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10,11));
    int index=BinarySearch.BinarySearchInSortedArray(nums, 10);
    System.out.println(index);
}

}