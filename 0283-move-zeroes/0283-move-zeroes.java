class Solution {
    public void moveZeroes(int[] nums) {
        int i,temp,nzi=0;
        for(i=0;i<nums.length;i++)
        {
            if(nums[i]!=0)
            {
                temp = nums[i];
                nums[i] = nums[nzi];
                nums[nzi++] = temp;
            }
        }
    }
}