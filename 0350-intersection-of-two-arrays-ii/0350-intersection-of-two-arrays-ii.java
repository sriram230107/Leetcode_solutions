class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
       HashMap<Integer,Integer> map1=new HashMap<>();
       HashMap<Integer,Integer> map2=new HashMap<>();
       HashSet<Integer> set=new HashSet<>();
       List<Integer> lst=new ArrayList<>();

       for(int i=0;i<nums1.length;i++)
       {
            map1.put(nums1[i],map1.getOrDefault(nums1[i],0)+1);
       }

       for(int i=0;i<nums2.length;i++)
       {
            map2.put(nums2[i],map2.getOrDefault(nums2[i],0)+1);
       }

       if(nums1.length>=nums2.length)
       {
            for(int i=0;i<nums2.length;i++)
            {
                int num=nums2[i];

                if(map1.containsKey(num) && !set.contains(num))
                {
                    int min=Math.min(map1.get(num),map2.get(num));

                    for(int j=0;j<min;j++)
                    {
                        lst.add(num);
                    }

                    set.add(num);
                }
            }
       }
       else
       {
            for(int i=0;i<nums1.length;i++)
            {
                int num=nums1[i];

                if(map2.containsKey(num) && !set.contains(num))
                {
                    int min=Math.min(map1.get(num),map2.get(num));

                    for(int j=0;j<min;j++)
                    {
                        lst.add(num);
                    }

                    set.add(num);
                }
            }
       }

       int s=lst.size();
       int []arr=new int[s];

       for(int i=0;i<s;i++)
       {
            arr[i]=lst.get(i);
       }

       return arr;
    }
}