class Solution {
    double avg(int v,int k)
    {
        return (double) v/k;
    }
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int count=0;
        int sum=0;
        int n=arr.length;
        for(int i=0;i<k;i++)
        {
            sum=sum+arr[i];
        }
        if(avg(sum,k) >= threshold)
        {
            count++;
        }
        for(int i=k;i<n;i++)
        {
            sum=sum+arr[i]-arr[i-k];
        if(avg(sum,k) >= threshold)
        {
            count++;
        }
        }
        return count;
    }
}