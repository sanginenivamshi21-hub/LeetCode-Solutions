// class Solution {
//     public int findMin(int[] nums) {
//         int pivot=findPivot(nums);
//         if(pivot+1==nums.length)
//            return nums[0];
//         return nums[pivot+1];
//     }
//     int findPivot(int[] nums){
//         int start=0,end=nums.length-1;
//         while(start<=end){
//             int mid=start+(end-start)/2;
//             if(mid<end && nums[mid]>nums[mid+1])
//                 return mid;
//             else if(mid>start && nums[mid]<nums[mid-1])
//                 return mid-1;
//             if(nums[start]==nums[mid] && nums[mid]==nums[end]){
//                 if(start<end && nums[start]>nums[start+1])
//                     return start;
//                 start++;
//                 if(start<end && nums[end]<nums[end-1])
//                     return end-1;
//                 end--;
//             }
//             else if(nums[start]<nums[mid] || nums[start]==nums[mid] && nums[mid]<nums[end])
//                 start=mid+1;
//             else 
//                 end=mid-1;
//         }
//         return -1;
//     }
// }
class Solution {
    public int findMin(int[] nums) {
        int start=0,end=nums.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(nums[mid]<nums[end])
                end=mid;
            else if(nums[mid]>nums[end])
                start=mid+1;
            else
                end--;
        }
        return nums[start];
    }
}