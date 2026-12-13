class Solution {
    public int findDuplicate(int[] nums) {
        // Arrays.sort(nums);
        // for(int i=1;i<nums.length;i++){
        //     if(nums[i]==nums[i-1])
        //        return nums[i];
        // }
        // return -1;
        int i=0;
        while(i<nums.length){
            int correct=nums[i]-1;
            if(nums[i]!=nums[correct])
                swap(nums,i,correct);
            else
                i++;
        }
        for(i=0;i<nums.length;i++){
            if(nums[i]!=i+1)
                return nums[i];
        }
        return -1;
    }
    void swap(int[] nums,int a,int b){
        nums[a]=nums[a]+nums[b];
        nums[b]=nums[a]-nums[b];
        nums[a]=nums[a]-nums[b];
    }
}