class Solution {
    public int countDigits(int num) {
     
        int count = 0,lastDig=num;
        while(lastDig > 0)
        {
           int val = lastDig % 10;
            if(num%val == 0)
            {
            count++;
            }
            lastDig /=10;
        }
        return count;
    }
}