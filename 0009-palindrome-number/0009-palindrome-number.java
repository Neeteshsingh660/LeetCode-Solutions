class Solution {
    public boolean isPalindrome(int x) {
        int n=x;
        if(x<0) return false;
        int rev=0;
        while(x!=0)
        {
            int r=x%10;
            rev=rev*10+r;
            x=x/10;
        }
        if(rev==n) return true;
        return false;
    }
}