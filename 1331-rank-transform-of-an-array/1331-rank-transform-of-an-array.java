class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int count=0;
        int[] sorted=new int[arr.length];
        for(int i=0;i<arr.length;i++)
            sorted[i]=arr[i];
        Arrays.sort(sorted);
        HashMap<Integer,Integer> map=new HashMap<>();
        int rank=1;
        for(int i=0;i<arr.length;i++){
            if(!(map.containsKey(sorted[i]))){
                map.put(sorted[i],rank);
                rank++;
            }   
        }
        int[] ans=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            ans[i]=map.get(arr[i]);
        }
        return ans;
    }
}