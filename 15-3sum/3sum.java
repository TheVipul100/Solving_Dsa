class Solution {
    public List<List<Integer>> threeSum(int[] nums) 
    {
           int n = nums.length;
        Set<List<Integer>> unique = new HashSet<>();
        for(int i=0;i<n;i++)
        {
       Set<Integer> set = new HashSet<>();
            for(int j=i+1;j<n;j++)
            {
             int result = - (nums[i]+nums[j]); 
            
                    if(set.contains(result))
                    {
                    List<Integer> triplet = new ArrayList<>( Arrays.asList( nums[i],nums[j], result ));
                    
                    Collections.sort(triplet);
                    unique.add(triplet);
                    }
                    set.add(nums[j]);
                }
            }
        return new ArrayList<>(unique);


    }
}