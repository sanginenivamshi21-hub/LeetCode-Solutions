class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        double min=(nums[0]+nums[n-1])/2.000000;
        for(int i=1;i<n/2;i++){
            double avg=(nums[i]+nums[n-i-1])/2.000000;
            if(avg<min)
               min=avg;
        }
        return min;
    }
}