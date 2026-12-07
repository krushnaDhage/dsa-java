// // // class Solution {
// // //     public int missingNumber(int[] nums) {
// // //         Arrays.sort(nums);
// // //       for(int i=0;i<nums.length;i++)
// // //       {
// // //         if(nums[i]!=i)
// // //         {
// // //             return i;
// // //         }
// // //       }
// // //         return nums.length;
// // //     }
// // // }
// // class Solution {
// //     public int missingNumber(int[] nums) {
// //         int n = nums.length;
// //         int i = 0;

// //         while (i < n) {
// //             int correct = nums[i];

// //             if (nums[i] < n && nums[i] != nums[correct]) {
// //                 int temp = nums[i];
// //                 nums[i] = nums[correct];
// //                 nums[correct] = temp;
// //             } else {
// //                 i++;
// //             }
// //         }

// //         for (i = 0; i < n; i++) {
// //             if (nums[i] != i) {
// //                 return i;
// //             }
// //         }

// //         return n;
// //     }
// // }
// class Solution {
//     public int missingNumber(int[] nums) {
//         int xor = nums.length;

//         for (int i = 0; i < nums.length; i++) {
//             xor = xor ^ i ^ nums[i];
//         }

//         return xor;
//     }
// }
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        long sum = (long) n * (n + 1) / 2;

        for (int num : nums) {
            sum -= num;
        }

        return (int) sum;
    }
}