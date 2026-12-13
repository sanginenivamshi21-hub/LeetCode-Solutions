class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        // boolean[] marked=new boolean[nums.length+1];
        // List<Integer> list=new ArrayList<>();
        // for(int num:nums){
        //     marked[num]=true;
        // }
        // for(int i=1;i<marked.length;i++){
        //     if(!marked[i])
        //         list.add(i);
        // }
        // return list;
        int i=0;
        while(i<nums.length){
            int correct=nums[i]-1;
            if(nums[i]!=nums[correct])
                swap(nums,i,correct);
            else
                i++;
        }
        List<Integer> list=new ArrayList<>();
        for(i=0;i<nums.length;i++){
            if(nums[i]!=i+1){
                list.add(i+1);
            }
        }
        return list;
    }
    void swap(int[] nums,int a,int b){
        nums[a]=nums[a]+nums[b];
        nums[b]=nums[a]-nums[b];
        nums[a]=nums[a]-nums[b];
    }
}