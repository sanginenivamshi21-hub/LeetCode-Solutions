class Solution {
    public boolean isReachableAtTime(int sx, int sy, int fx, int fy, int t) {
        if(sx==fx && sy==fy && t==1) return false;
        long a=Math.abs(sx-fx);
        long b=Math.abs(sy-fy);
        int max=(a>b)?(int)a:(int)b;
        return (max<=t)?true:false;
    }
}