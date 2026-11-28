// Dynamic programming
// class Solution {
//     public int maxProduct(int[] nums) {
//         int max=nums[0];
//         int min=nums[0];
//         int result=nums[0];

//         for(int i=1;i<nums.length;i++)
//         {
//             int temp=Math.max(nums[i],Math.max(max*nums[i],min*nums[i]));
//             min=Math.min(nums[i],Math.min(max*nums[i],min*nums[i]));
//             max=temp;
//             result=Math.max(max,result);
//         }
//         return result;
//     }
// }

// prefix Suffix Approach
class Solution {
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;
        int prefix = 1;
        int suffix = 1;
        int result = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (prefix == 0) prefix = 1;
            if (suffix == 0) suffix = 1;

            prefix *= nums[i];
            suffix *= nums[n - 1 - i];

            result = Math.max(result, Math.max(prefix, suffix));
        }

        return result;
    }
}
