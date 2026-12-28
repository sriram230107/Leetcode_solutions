class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int []arr=new int[n];
        int[] diff = new int[n + 1];
        for(int i=0;i<lights.length;i++)
        {
            if(lights[i]!=0)
            {
                int l=Math.max(0,i-lights[i]);
                int r=Math.min(n-1,i+lights[i]);
                diff[l]++;
                diff[r+1]--;
            }
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=diff[i];
            if(sum>0){
                arr[i]=1;
            }
        }
        int count=0;
        int st=0;
        while(st<n)
        {
            if(arr[st]==1)
            {
                st++;
                continue;
            }
             int p=Math.min(n-1,st+1);
            for (int j=Math.max(0,p-1);j<=Math.min(n-1,p+1);j++){
                arr[j]=1;
            }
        count++;
        }
        return count;
    }
}