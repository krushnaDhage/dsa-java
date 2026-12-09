class Solution {
    public int differenceOfSums(int n, int m) {
        int t1=0;
        int t2=0;
        for(int i=1;i<=n;i++)
        {
            if(i%m==0)
            {
                t1=t1+i;
            }
            else
            {
                t2=t2+i;
            }
        }
        return t2-t1;
    }
}