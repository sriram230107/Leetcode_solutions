class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int a=0,b=0,c=0,d=0;
        int n=students.length;
        for(int i=0;i<n;i++)
        {
            if(students[i]==0)
            {
                a++;
            }
            if(students[i]==1)
            {
                b++;
            }

        }
        int count=0;
        for(int i=0;i<sandwiches.length;i++)
        {
            if(sandwiches[i]==0)
            {
                if(a!=0)
                {
                    a--;
                }
                else
                {
                    count=a+b;
                    break;
                }
            }
            else
            {
                if(sandwiches[i]==1)
                {
                    if(b!=0)
                    {
                        b--;
                    }
                    else
                    {
                        count=a+b;
                        break;
                    }
                }
            }
        }
        return count;
    }
}