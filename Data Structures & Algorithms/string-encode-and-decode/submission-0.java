class Solution {

    public String encode(List<String> strs) {

        StringBuilder result=new StringBuilder();

        for(String str:strs){
            result.append(str.length()).append(',');
        }

        result.append('#');

        for(String str:strs){
            result.append(str);
        }

        return result.toString();
        


        
    }

    public List<String> decode(String str) {

        List<String> result=new ArrayList<>();
        List<Integer> sizes=new ArrayList<>();

        int i=0;

        while(str.charAt(i)!='#'){
            StringBuilder curr=new StringBuilder();
            while(str.charAt(i)!=','){
                curr.append(str.charAt(i));
                i++;
            }

            sizes.add(Integer.parseInt(curr.toString()));
            i++;

        }

        i++;

        for(int size:sizes){
            result.add(str.substring(i,i+size));
            i+=size;
        }
        return result;

    }
}
