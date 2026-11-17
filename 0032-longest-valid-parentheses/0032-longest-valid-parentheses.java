// class Solution {
//     public int longestValidParentheses(String s) {
//         Stack<Integer> stack=new Stack<>();
//         stack.push(-1);
//         int maxLength=0;
//         for(int i=0;i<s.length();i++)
//         {
//             if(s.charAt(i)=='(')
//             {
//                 stack.push(i);
//             }
//             else
//             {
//                 stack.pop();
//                 if(stack.isEmpty())
//                 {
//                     stack.push(i);
//                 }
//                 else
//                 {
//                     maxLength=Math.max(maxLength,i-stack.peek());
//                 }
//             }
//         }
//         return maxLength;
//     }
// }

//Two-Pass Counters

class Solution{
    public int longestValidParentheses(String s)
    {
        int left=0;
        int right=0;
        int maxlen=0;

        //left-right pass
        int n=s.length();
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)=='(')
                left++;
            else
                right++;

            if(left==right)
                maxlen=Math.max(maxlen,2*right);
            else if(right > left)
                left=right=0;
        }

        left=right=0;
        for(int i=n-1;i>=0;i--)
        {
            if(s.charAt(i)=='(')
                left++;
            else
                right++;

            if(left==right)
                maxlen=Math.max(maxlen,2*left);
            else if(right < left)
                left=right=0;
        }
    return maxlen;
    }
}