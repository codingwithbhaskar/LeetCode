class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int sum=nums[0];
        for(int i=2;i<nums.length;i+=2)
        {
            sum+=nums[i];
        }
        return sum;
    }
}