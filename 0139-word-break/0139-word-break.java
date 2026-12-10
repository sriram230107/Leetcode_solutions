class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
       Set<String> bp= new HashSet<>(wordDict);
       boolean[] val=new boolean[s.length()+1];
       val[0]=true;

       for(int end=1;end<=s.length();end++)
       {
        for(int strt=0;strt<end;strt++)
        {
            if(val[strt] && bp.contains(s.substring(strt,end)))
            {
                val[end]=true;
                break;
            }
        }
       }
       return val[s.length()];
    }
}