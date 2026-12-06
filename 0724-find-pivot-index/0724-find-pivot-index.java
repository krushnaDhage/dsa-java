class Solution {
    public int pivotIndex(int[] nums) {
        int tsum=0;
        int rightsum=0;
        for(int i=0;i<nums.length;i++)
        {
            tsum=tsum+nums[i];
        }
        int leftsum=0;
        for(int i=0;i<nums.length;i++)
        {
          
            rightsum=tsum-leftsum-nums[i];
            if(rightsum==leftsum){
            return i;
            }
           leftsum=leftsum+nums[i];
        }
       return -1; 
    }
}