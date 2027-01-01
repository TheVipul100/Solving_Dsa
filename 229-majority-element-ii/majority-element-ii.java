class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        int n = nums.length;
        int condition = n/3;
        HashMap<Integer,Integer> map = new HashMap<>();

        List<Integer> list = new ArrayList<>();


        for(int i=0;i<n;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            if(map.get(nums[i]) > condition && !list.contains(nums[i]))  // duplicates should not be added if arr[5,5,5]
            {
                list.add(nums[i]);
            }
        }

        return list;
    }
}