class Solution {
    public int calPoints(String[] ops) {
         int value1;
        int value2;
        int ans = 0;
        Stack<Integer>stk = new Stack<>();
        
        for(var i:ops)
        {
            if(i.equals("C"))
            {
                stk.pop();
            }
            else if(i.equals("D"))
            {
                stk.push(stk.peek()*2);
            }
            else if(i.equals("+"))
            {
                value1 = stk.peek();
                stk.pop();
                value2 = stk.peek();
                stk.push(value1);
                stk.push(value1 + value2);
            }
            else
            {
                stk.push(Integer.parseInt(i)); //stoi() to convert string into integer 
            }
        }
        while(stk.size() != 0)
        {
            ans += stk.peek();
            stk.pop();
        }
        return ans;
    }
}