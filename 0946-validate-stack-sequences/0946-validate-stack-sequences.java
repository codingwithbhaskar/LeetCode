// class Solution {
//     public boolean validateStackSequences(int[] pushed, int[] popped) {
//         Stack<Integer> stack=new Stack<>();
//         int j=0;
//         for(int x : pushed)
//         {
//             stack.push(x);
//             while(!stack.isEmpty() && popped[j]==stack.peek())
//             {
//                 stack.pop();
//                 j++;
//             }
//         }
//         return stack.isEmpty();
//     }
// }

class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int i=0;
        int j=0;
        for(int x:pushed)
        {
            pushed[i]=x;
            i++;
            while(i>0 && pushed[i-1]==popped[j])
            {
                i--;
                j++;
            }
        }
        return i==0;
    }
}