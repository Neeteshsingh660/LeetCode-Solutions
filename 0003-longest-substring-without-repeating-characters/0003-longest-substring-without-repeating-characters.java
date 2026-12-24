class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> h=new HashMap<>();
        int l=0;
        int max=0;
        int r=0;
        while(r<s.length())
        {
          if(h.containsKey(s.charAt(r)))
          {
            if(h.get(s.charAt(r))>=l)
            {
                l=h.get(s.charAt(r))+1;
            }
          }
        
          max=Math.max(max,r-l+1);
          h.put(s.charAt(r),r);
          r=r+1;
         
        }
        return max;
        
        }
    }
