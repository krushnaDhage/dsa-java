class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int sum = 0;
        int j = 0;
        int size = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            sum = sum + nums[i];
            if (sum >= target) {
                while (sum >=target && j < n) {
                    size = Math.min(size, i - j+1);
                    sum = sum - nums[j];
                    j++;
                }
            }
            


        }
        return size==Integer.MAX_VALUE?0:size;
    }
}