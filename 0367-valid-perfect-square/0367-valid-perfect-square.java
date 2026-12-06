class Solution {
    public boolean isPerfectSquare(int num) {
        int high=num;
        int low=0;
        while(low<=high)
        {
            long mid=low+(high-low)/2;
            if(mid*mid==num)
            {
                return true;
            }
            else if(mid*mid>num)
            {
                high=(int)mid-1;
            }
            else
            {
                low=(int)mid+1;
            }
        }
        return  false;
    }
}