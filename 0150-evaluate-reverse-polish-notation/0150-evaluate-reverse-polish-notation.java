class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack=new Stack<>();
        int a;
        int b;
        for(int i=0;i<tokens.length;i++)
        {
            String ch=tokens[i];
            if("+-/*".contains(ch))
            {
                b=stack.pop();
                a=stack.pop();
                switch(ch)
                {
                    case "+":
                        stack.push(a+b);
                        break;
                    case "-":
                        stack.push(a-b);
                        break;
                    case "^":
                        int res=1;
                        for(int n=1;n<b;n++)
                            res*=a;
                        stack.push(res);
                        break;
                    case "*":
                        stack.push(a*b);
                        break;
                    case "/":
                        stack.push(a/b);
                        break;
                    case "%":
                        stack.push(a%b);
                        break;
                }
            }
            else
            {
                stack.push(Integer.parseInt(ch));
            }
        }
        return stack.pop();
    }
}