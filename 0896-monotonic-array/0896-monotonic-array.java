class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean isDecresing=true;
        boolean isIncreasing=true;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]>nums[i-1])
                isDecresing=false;
            if(nums[i]<nums[i-1])
                isIncreasing=false;
            if(!isDecresing  && !isIncreasing)
                return false;
        }
        return (isIncreasing || isDecresing);
    }
}