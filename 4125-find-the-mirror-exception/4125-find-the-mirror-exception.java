class Solution {
    public int findMirrorException(int[] nums) {
        for(int n:nums)
            if(!find(reverse(n),nums))
                return n;
        return -1;
    }
    int reverse(int n){
        int rev=0,temp=n;
        while(n>0){
            rev = rev*10 + n%10;
            n /=10;
        }
        return rev;
    }
    boolean find(int n,int[] arr){
        for(int a:arr)
            if(a==n)
                return true;
        return false;
    }
}