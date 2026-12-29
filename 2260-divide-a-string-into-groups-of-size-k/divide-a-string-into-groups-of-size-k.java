class Solution {
    public String[] divideString(String s, int k, char fill) {
    //    List<String> list = s.stream()
    //    .skip((k-1)*fill)
    //    .limit(fill)
    //    .collect(Collectors.toList());
    //    String[] arr = list.toArray(new String[0]);
    // return arr;
   int group = (s.length() + k-1 )/ k; // k-1 = round about to get 4 otherwise 3 
   String[] result = new String[group];
   for(int i=0;i<group;i++)
   {
   int start = i*k;
   int end = Math.min(start + k, s.length()) ;
   
   String part = s.substring(start , end); 

   while(part.length() < k )  // for the sub-string with last letter <3 for j we iterate and add x = 2 times
   {
    part+= fill;  // concatenating string
   }
   result[i] = part;
   }
   return result;
}
}