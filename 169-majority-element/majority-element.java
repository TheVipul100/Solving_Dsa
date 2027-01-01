class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
    // HashMap<Integer, Integer> map = new HashMap<>();

    //      for (int i = 0; i < n; i++) {
    //         map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

    //          int count = map.get(nums[i]);
    //    if(count > n/2 )
    //      return nums[i];
    //     }
       
    //  return 0;
    // }
  
    int count = 0 ;
    int ele=0;

    for(int i = 0 ;i<n;i++)
    {
        if(count == 0)  // starting check and when again the count becomes 0 after inc. & decre then again consider a new element as the ele and make count = 1
        {
          count = 1;
          ele = nums[i];
        }
        else if(nums[i] == ele)  //starting index considered == ele then increment the count
        {
            count++;
        }
        else // if other element decrease the count
        {
         count--;
        }
    }
   
   int counter =0;
   for(int itr : nums)
   {
      if(itr == ele)
      {
        counter ++;
      }
      if(counter>n/2)
      return itr;
   }
 return 0;
    }
}