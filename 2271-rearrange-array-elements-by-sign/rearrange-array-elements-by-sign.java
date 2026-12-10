class Solution {

    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> positives = new ArrayList<>();
        ArrayList<Integer> negatives = new ArrayList<>();
 
        for (int value : nums) {
            if (value > 0) {
                positives.add(value);
            }
            else {
                negatives.add(value);
            }
        }
 
        int[] result = new int[n];
        for (int i = 0; i < n / 2; i++) {
            result[2 * i] = positives.get(i);
            result[2 * i + 1] = negatives.get(i);
        }
 
        return result;
    }
}