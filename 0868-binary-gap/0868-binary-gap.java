class Solution {
    public int binaryGap(int n) {
       String s=Integer.toBinaryString(n);
       int i=-1;
       int gap=0;
       int maxGap=0;
       for(int j=0;j<s.length();j++){
        if(s.charAt(j)=='1'){
            if(i!=-1){
                gap=j-i;
                if(gap>maxGap)
                  maxGap=gap;
            }
            i=j;
        }
       }
       return maxGap;
    }
}