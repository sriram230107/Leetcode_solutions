class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Stack<Integer> stk=new Stack<>();
        int []arr=new int[temp.length];
        for(int i=0;i<temp.length;i++)
        {
            if(stk.isEmpty())
            {
                stk.push(i);
                continue;
            }
            else
            {
                if(temp[i]<=temp[stk.peek()])
                {
                    stk.push(i);
                }
                else
                {
                    while(!stk.isEmpty() && temp[stk.peek()]<temp[i])
                    {
                        arr[stk.peek()]=i-stk.peek();
                        stk.pop();
                    }
                    stk.push(i);

                }
            }
        }
        return arr;
    }
}