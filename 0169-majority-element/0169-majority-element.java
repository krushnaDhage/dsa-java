// class Solution {
//     public int majorityElement(int[] nums) {
//         HashMap<Integer, Integer> map = new HashMap<>();

//         for (int i = 0; i < nums.length; i++) {
//             map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

//             if (map.get(nums[i]) > nums.length / 2) {
//                 return nums[i];
//             }
//         }
//         return 0;
//     }
// }
class Solution
{
    public int majorityElement(int[] nums)
    {
        int candidate=nums[0];
        int count=1;
        for(int i=1;i<nums.length;i++)
        {
            if(count==0)
            {
                candidate=nums[i];
                count++;
            }
            else if(candidate !=nums[i])
            {
                count--;
            }
            else
            {
                count++;
            }
        }
        return candidate;
    }
}