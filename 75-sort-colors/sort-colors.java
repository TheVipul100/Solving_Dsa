class Solution {
    public void sortColors(int[] nums) {
        // Arrays.sort(nums);
        int zeroCount = 0; // red
        int oneCount = 0; // white
        int twoCount = 0; //blue
 
        // Count how many times each allowed value appears.
        for (int value : nums) {
            // Increase the counter that matches the current value.
            if (value == 0) {
                zeroCount++;
            } else if (value == 1) {
                oneCount++;
            } else {
                twoCount++;
            }
        }
 
        for (int i = 0; i<nums.length; i++)
         {
            if(zeroCount > 0)
            {
                nums[i] = 0;
                zeroCount--;
            }
            else if(oneCount > 0)
            {
                nums[i] = 1;
                oneCount --;
            }
            else
            {
                nums[i] = 2;
                twoCount--;
            }
        }
    }
}