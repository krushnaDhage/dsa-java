class Solution {
    public int[] buildArray(int[] nums) {
        int n=nums.length;
        int result[]=new int[n];
        for(int i=0;i<n;i++)
        {
            int n1=nums[i];
            result[i]=nums[n1];
        }
        return result;
    }
}