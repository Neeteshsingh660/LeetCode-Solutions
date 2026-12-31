class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder p=new StringBuilder("");
        s=s.toLowerCase();
        for(int i=0;i<s.length();i++)
        {
            if((s.charAt(i)>='a'&&s.charAt(i)<='z'||s.charAt(i)>='0'&&s.charAt(i)<='9'))
            {
                p.append(s.charAt(i));
            }
        }
        int l=0;
        int r=p.length()-1;
        while(l<r)
        {
            if(p.charAt(l)!=p.charAt(r))
            {
                return false;
            }
            l++;
            r--;
        }
        
        return true;
    }
}