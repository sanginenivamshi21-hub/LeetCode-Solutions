/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int start=1,end=n;
        if (n==1) return 1;
        while(start<=end){
            int mid=start+(end-start)/2;
            boolean middle=isBadVersion(mid);
            if(middle==false)
                start=mid+1;
            else
                end=mid-1;
        }
        return start;
    }
}