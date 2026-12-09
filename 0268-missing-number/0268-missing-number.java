class Solution {
    public int missingNumber(int[] nums) {
        //  int x=nums.length;
        //  for (int i=0;i<nums.length;i++){
        //     x ^=i;
        //     x ^=nums[i];
        //  }
        //  return x;
        int i=0,ans=-1;
        while(i<nums.length){
            if(nums[i]==nums.length){
                ans=i;
                i++;
                continue;
            }
            if(nums[i]!=i){
                swap(nums,i,nums[i]);
            }else{
                i++;
            }
        }
        return ans!=-1?ans:nums.length;
    }
    void swap(int[] arr,int first,int second){
            int temp=arr[first];
            arr[first]=arr[second];
            arr[second]=temp;
        }
}