class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        List<Double> list=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n/2;i++){
            double avg=(nums[i]+nums[n-i-1])/2.000000;
            if(!list.contains(avg))
                list.add(avg);
        }
        return min(list);
    }
    double min(List<Double> list){
        double min=list.get(0);
        for(int i=1;i<list.size();i++){
            if(list.get(i)<min)
                min=list.get(i);
        }
        return min;
    }
}