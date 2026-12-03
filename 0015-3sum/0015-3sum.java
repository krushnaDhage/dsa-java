import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        if (nums == null || nums.length < 3) return Collections.emptyList();

        int minVal = nums[0];
        int maxVal = nums[0];

        for (int num : nums) {
            if (num < minVal) minVal = num;
            if (num > maxVal) maxVal = num;
        }

        // Early exit if all elements are positive or all negative
        if (minVal > 0 || maxVal < 0) return Collections.emptyList();

        int[] count = new int[maxVal - minVal + 1];
        for (int num : nums) {
            count[num - minVal]++;
        }

        List<List<Integer>> result = new ArrayList<>();

        // Case 1: Three zeros [0, 0, 0]
        if (minVal <= 0 && maxVal >= 0 && count[-minVal] >= 3) {
            result.add(Arrays.asList(0, 0, 0));
        }

        // Collect unique elements in sorted order
        int[] unique = new int[count.length];
        int uniqueCount = 0;
        for (int i = 0; i < count.length; i++) {
            if (count[i] > 0) {
                unique[uniqueCount++] = i + minVal;
            }
        }

        // Case 2: Duplicate pairs [x, x, -2x] for non-zero x
        for (int i = 0; i < uniqueCount; i++) {
            int num1 = unique[i];
            if (num1 == 0) continue;

            if (count[num1 - minVal] >= 2) {
                int target = -2 * num1;
                if (target >= minVal && target <= maxVal && count[target - minVal] > 0) {
                    // Include target if it's different from num1
                    if (target != num1) {
                        // Avoid adding duplicates: only process when num1 < target (or sort)
                        int a = Math.min(num1, target);
                        int b = Math.max(num1, target);
                        if (num1 < target) {
                            result.add(Arrays.asList(num1, num1, target));
                        } else {
                            result.add(Arrays.asList(target, num1, num1));
                        }
                    }
                }
            }
        }

        // Case 3: Three distinct elements [num1, num2, num3]
        for (int i = 0; i < uniqueCount; i++) {
            int num1 = unique[i];

            if (num1 > 0) break; // Cannot sum to 0 if smallest number is > 0

            for (int j = i + 1; j < uniqueCount; j++) {
                int num2 = unique[j];
                int num3 = -(num1 + num2);

                if (num3 <= num2) break; // Keep num1 < num2 < num3 ordering

                if (num3 <= maxVal && count[num3 - minVal] > 0) {
                    result.add(Arrays.asList(num1, num2, num3));
                }
            }
        }

        return result;
    }
}