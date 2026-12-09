class Solution {
    public int mirrorDistance(int n) {
       
        int n2=n;
        int rev=0;
        while(n>0)
        {
            int digit=n%10;
            n=n/10;
            rev=rev*10+digit;
        }
        return Math.abs(n2-rev);
    }
}