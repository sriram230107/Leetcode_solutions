class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map= new HashMap<>();
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++)
        {
            map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i), 0) + 1);
        }
        for(int i:map.keySet())
        {
            int a=0;
            if(map.get(i)%2!=0)
            {
                l.add(i);
                a++;

            }
        }
        Collections.sort(l);
        return l;
    }
}