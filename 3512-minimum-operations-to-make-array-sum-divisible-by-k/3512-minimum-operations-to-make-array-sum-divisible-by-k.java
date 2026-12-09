class Solution {
    public int minOperations(int[] nums, int k) {
        int s=0;
        int n=nums.length;
        int count=0;
        for(int i=0;i<n;i++)
        {
            s=s+nums[i];
        }
        if(s%k==0)
        {
            return 0;
        }
        else
        {
            while(s%k!=0)
            {
                count++;
                s=s-1;
            }
        }
       return count; 
    }
}