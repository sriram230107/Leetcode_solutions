class Solution {
    public void wiggleSort(int[] nums) {
        int n=nums.length;
        int n1=0;
        int n2=0;
        if(n%2==1)
        {
            n1=(n/2)+1;
            n2=n/2;
        }
        else
        {
            n1=n/2;
            n2=n/2;
        }
        int rn=n1;
        int rnn=n2;
        Arrays.sort(nums);
        int []arr1=new int[n1];
        int []arr2=new int[n2];
        int []ans=new int[n];
        for(int i=0;i<n;i++)
        {
            if(i<n1)
            {
                arr1[rn-1]=nums[i];
                rn--;
            }
            else
            {
                arr2[rnn-1]=nums[i];
                rnn--;
            }
        }
        int a=0;
        int b=0;
        int c=0;
        for(int i=0;i<n1 && i<n2;i++)
        {
            nums[c]=arr1[a];
            nums[c+1]=arr2[b];
            a=a+1;
            b=b+1;
            c=c+2;
        }
        if(n%2==1)
        {
            nums[n-1]=arr1[n1-1];
        }
        
    }
}