class Solution {
    public int[] simulateArray(int[] nums, int k) {
        for(int s=0; s<k; s++)
        {
            int[] up = nums.clone();
            for(int i=0; i<up.length; i++)
            {
            
                if(i>0 && nums[i] > nums[i - 1])
                {
                    up[i] += 1;
                   
                }
                if(i<up.length-1 && nums[i] <= nums[i + 1])
                {
                    up[i] -= 1;
                  
                }
            
                
            }
            nums = up;
        }
        return nums;
    }
}