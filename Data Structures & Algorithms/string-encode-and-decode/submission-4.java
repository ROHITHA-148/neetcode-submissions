class Solution {

    public String encode(List<String> strs) {
        String result=new String();
        for(String s:strs){
            int len=s.length();
            result=result+len;
            result=result+'#';
            result=result+s;
        }

        return result;
    }

    public List<String> decode(String str) {
           String temp=new String();
           List<String> result=new ArrayList<>();
           int i=0;
           while(i<str.length()){
            int delimiter=str.indexOf('#',i);
             int n=Integer.parseInt(str.substring(i,delimiter));
               temp=str.substring(delimiter+1,delimiter+n+1);
               result.add(temp);
               i=delimiter+n+1;
            }
            
           return result;
           }
}
