class Solution {
    public int firstMatchingIndex(String s) {
        char[] c = s.toCharArray();
        for(int i=0;i<=c.length/2;i++)
        {
            if(c[i] == c[c.length-i-1])
            {
                return i;
            }
        }
        return -1;
    }
}