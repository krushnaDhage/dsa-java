class Solution {
    public void rotate(int[] nums, int k) {
      
        int n=nums.length;
        int l=n-1;
        k=k%n;
        for(int i=0;i<n/2;i++)
        {
            int temp=nums[i];
            nums[i]=nums[l];
            nums[l]=temp;
            l--;
        }
        int m=k-1;
        for(int i=0;i<m;i++)
        {
            int temp=nums[i];
            nums[i]=nums[m];
            nums[m]=temp;
            m--;
        }
        int h=n-1;
        for(int i=k;i<h;i++)
        {
             int temp=nums[i];
            nums[i]=nums[h];
            nums[h]=temp;
            h--;
        }
    }
}