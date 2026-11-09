class Solution {
    public boolean isPalindrome(int x) {
        if(x<0)
            return false;
        int sum=0;
        int ox=x;
        while(x>0)
        {
            int rem=x%10;
            sum=(sum*10)+rem;
            x/=10;
        }
        return ox==sum;
    }
}