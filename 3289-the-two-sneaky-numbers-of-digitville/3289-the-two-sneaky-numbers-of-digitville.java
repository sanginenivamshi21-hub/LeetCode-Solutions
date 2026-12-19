class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int i=0,j=0;
        int[] ans=new int[2];
        while(i<nums.length){
            int correct=nums[i];
            if(nums[i]!=nums[correct])
                swap(i,correct,nums);
            else
                i++;
        }
        for(i=0;i<nums.length;i++){
            if(i!=nums[i]){
                ans[j++]=nums[i];
            }
        }
        return ans;
    }
    void swap(int a,int b,int[] arr){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}