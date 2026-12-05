class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans =new ArrayList<>();

        HashMap<String, List<String>>hm=new HashMap<>();
        for(String str:strs){
            
            char[] chara=str.toCharArray();
            Arrays.sort(chara);

            String s=new String(chara);

            if(!hm.containsKey(s)){
                hm.put(s,new ArrayList<>());
            }
            hm.get(s).add(str);

        }
        return new ArrayList<>(hm.values());
    }
}
