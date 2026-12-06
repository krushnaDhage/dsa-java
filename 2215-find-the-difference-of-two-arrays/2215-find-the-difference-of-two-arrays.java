class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        
        List<List<Integer>> result=new ArrayList<>();
        int i=0;
       int j=0;
       List<Integer> list=new ArrayList<>();
       List<Integer> list2=new ArrayList<>();
       while(i<nums1.length && j<nums2.length)
       {
        if(nums1[i]==nums2[j])
        {
          
            int temp=nums1[i];
            while(i<nums1.length && nums1[i]==temp)
            {
                i++;
            }
            while(j<nums2.length && nums2[j]==temp)
            {
                j++;
            }
        }
      else if(nums1[i]<nums2[j])
        {
            list.add(nums1[i]);
             int temp=nums1[i];
            while(i<nums1.length && nums1[i]==temp)
            {
                i++;
            }
        }
        else
        {
            list2.add(nums2[j]);
                         int temp=nums2[j];

             while(j<nums2.length && nums2[j]==temp)
            {
                j++;
            }
        }
       }
       while(i<nums1.length)
       {
        list.add(nums1[i]);
          int temp=nums1[i];
            while(i<nums1.length && nums1[i]==temp)
            {
                i++;
            }
       }
       while(j<nums2.length)
       {
        list2.add(nums2[j]);
        int temp=nums2[j];
         while(j<nums2.length && nums2[j]==temp)
            {
                j++;
            }
       }
       result.add(list);
       result.add(list2);
        return result;
    }
}