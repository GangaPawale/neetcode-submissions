class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer,Integer> m=new HashMap<Integer,Integer> ();

        for(int i=0;i<nums.length;i++){

            m.put(nums[i], m.getOrDefault(nums[i], 0) + 1);

        }
        
        Map<Integer, Integer> sortedMap = m.entrySet()
    .stream()
    .sorted(Map.Entry.<Integer,Integer>comparingByValue().reversed())
    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));


    int [] ans=new int [k];
    int i=0;
    for(Integer n:sortedMap.keySet()){
        if(i==k)break;
        ans[i++]=n;
    }

return ans;
    


    

        

    }
}
