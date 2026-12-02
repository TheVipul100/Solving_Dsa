class Solution {
    public int subarraysDivByK(int[] arr, int k) {
         int n = arr.length, answer = 0;
        Map<Integer, Integer> prevCount = new HashMap<>();
        int sum = 0;

        for (int i = 0; i < n; i++) 
        {
          sum = ((sum + arr[i]) % k + k) % k;
                if (sum == 0)
                      answer += 1;

                 answer += prevCount.getOrDefault(sum, 0);

                  prevCount.put(sum, prevCount.getOrDefault(sum, 0) + 1);
              }
              return answer;
    }
}