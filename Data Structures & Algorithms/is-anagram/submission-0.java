class Solution {
    public boolean isAnagram(String s, String t) {
        Hashtable<Character,Integer>ht=new Hashtable<>();

        for(int i=0;i<s.length();i++){

            if(ht.containsKey(s.charAt(i))){
                ht.put(s.charAt(i),ht.get(s.charAt(i))+1);
            }else{
                ht.put(s.charAt(i),1);
            }

        }

        for(int i=0;i<t.length();i++){
            if(ht.containsKey(t.charAt(i))){
                ht.put(t.charAt(i),ht.get(t.charAt(i))-1);
            }else{
                ht.put(t.charAt(i),1);
            }
        }
        for(Map.Entry<Character,Integer>entry:ht.entrySet()){
            if(entry.getValue()!=0)return false;
        }
        return true;

    }
}
