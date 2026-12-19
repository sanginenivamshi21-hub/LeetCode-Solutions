class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int i=0;
        List<Integer> list=new ArrayList<>();
        while(i<nums.length){
            int correct=nums[i]-1;
            if(nums[i]!=nums[correct])
                swap(nums,i,correct);
            else
                i++;
        }
        for(i=0;i<nums.length;i++){
            if(i+1!=nums[i])
                list.add(nums[i]);
        }
        return list;
    }
    void swap(int[] arr,int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}