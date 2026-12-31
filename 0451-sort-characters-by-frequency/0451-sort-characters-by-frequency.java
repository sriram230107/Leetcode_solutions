class Solution {
    public String frequencySort(String s) {
        HashSet<Character> set=new HashSet<>();
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            set.add(s.charAt(i));
        }
        for(int i=0;i<s.length();i++)
        {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        
        char c=' ';
        int n=set.size();
        String str="";
        for(int i=0;i<n;i++)
        {
            int max=0;
            for(char a:set)
            {
                if(map.get(a)>max)
                {
                    max=map.get(a);
                    c=a;
                }
            }
            for(int j=0;j<max;j++)
            {
                str+=c;
            }
            set.remove(c);
            map.remove(c);
        }
        return str;

    }
}