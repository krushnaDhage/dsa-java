class Solution {
    public boolean isPalindrome(int x) {
        int orig=x;
        if(x<0)
        {
            return false;
        }
        int mod=0;
        int rev=0;
        while(x>0)
        {
            mod=x%10;
            rev=(rev*10)+mod;
            x=x/10;
        }
       return rev==orig;
    }
}