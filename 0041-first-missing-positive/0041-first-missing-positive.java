class Solution {
    public int firstMissingPositive(int[] nums) {
        int i=0;
        while(i<nums.length){
            if(nums[i]<=0 || nums[i]>=nums.length){
                i++;
                continue;
            }
            int correct=nums[i]-1;
            if(nums[i]!=nums[correct])
                swap(nums,i,correct);
            else
                i++;
        }
        for(i=0;i<nums.length;i++){
            if(nums[i]!=i+1)
                return i+1;
        }
        return nums[nums.length-1]+1;
    }
    void swap(int[] nums,int a,int b){
        int temp=nums[a];
        nums[a]=nums[b];
        nums[b]=temp;
    }
}