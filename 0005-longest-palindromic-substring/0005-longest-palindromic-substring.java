class Solution {
    public String longestPalindrome(String s) {
        if(s==null || s.length()==0)
            return"";
        int start=0;
        int maxLen=0;

        for(int i=0;i<s.length();i++)
        {
            int oddLen=expandFromCenter(s,i,i);
            int evenLen=expandFromCenter(s,i,i+1);
            int len=Math.max(evenLen,oddLen);
            
            if(len > maxLen)
            {
                maxLen=len;
                start=i-(len-1)/2;
            }
        }
        return s.substring(start,start+maxLen);
    }
    int expandFromCenter(String s,int left,int right)
    {
        while(left >=0 && right < s.length() && s.charAt(left)==s.charAt(right))
        {
            left--;
            right++;
        }
        return right-left-1;
    }

}