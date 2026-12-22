class Solution {
    public int missingInteger(int[] nums) {
        int count=1,max=1,maxSum=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[i-1]+1) break;
            maxSum+=nums[i];
        }
        Arrays.sort(nums);
        while(true){
            if(binarySearch(maxSum,nums)==-1)
                break;
            else
                maxSum++;
        }
        return maxSum;
    }
    int binarySearch(int key,int[] arr){
        int start=0,end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==key)
                return 0;
            if(arr[mid]>key)
                end=mid-1;
            else
                start=mid+1;
        }
        return -1;
    }
}