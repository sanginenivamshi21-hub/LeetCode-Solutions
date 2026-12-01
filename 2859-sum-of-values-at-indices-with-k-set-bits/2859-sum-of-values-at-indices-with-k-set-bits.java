class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int res=0;
        for(int i=0;i<nums.size();i++){
            int j=Integer.bitCount(i);
            if(j==k)
                res +=nums.get(i);
        }
        return res;
    }
}