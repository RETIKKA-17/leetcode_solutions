class Solution {
    public int pivotIndex(int[] nums) {
        int i,j;
        int totalsum=0;
        int leftsum=0;
        for(i=0;i<nums.length;i++)
        {
            totalsum+=nums[i];
        }
        for(i=0;i<nums.length;i++)
        {
            int rightsum = totalsum - leftsum - nums[i];
            if(rightsum == leftsum)
            {
                return i;
            }
            leftsum+=nums[i];
        }
        return -1;
    }
}