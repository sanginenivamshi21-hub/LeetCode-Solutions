class Solution {
    public int distinctAverages(int[] nums) {
        Arrays.sort(nums);
        List<Double> list=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n/2;i++){
            double avg=(nums[i]+nums[n-i-1])/2.000000;
            if(!list.contains(avg))
                list.add(avg);
        }
        return list.size();
    }
}