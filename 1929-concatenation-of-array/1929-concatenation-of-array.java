class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int n2=2*n;
        int arr[]=new int[n2];
        int i;
        for( i=0;i<n;i++)
        {
            arr[i]=nums[i];
        }
        for(int j=0;j<n;j++)
        {
            arr[i]=nums[j];
            i++;
        }
        return arr;
    }
}