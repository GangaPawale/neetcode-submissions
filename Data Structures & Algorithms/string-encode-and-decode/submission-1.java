class Solution {

    public String encode(List<String> strs) {
        StringBuilder res=new StringBuilder();

        for(String str:strs){
            res.append(str.length()).append(',').append(str);
        }
        return res.toString();

    }

    public List<String> decode(String str) {
        if(str.length()==0){
            return new ArrayList<String>();
        }

        int i=0;


        List<String> res=new ArrayList<>();

        while(i<str.length()){

            int  j=i;

            StringBuilder size=new StringBuilder();
            while(str.charAt(j)!=','){
                size.append(str.charAt(j));
                j++;
            }

            int length=Integer.parseInt(size.toString());

            i=j+1;

            res.add(str.substring(i,i+length));

            i=i+length;

        }
        return res;



    }
}
