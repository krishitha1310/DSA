class Solution {
    public String truncateSentence(String s, int k) {
        int c=0;
        StringBuilder str=new StringBuilder();
        int i=0;
        while(i<s.length()){
            while(i<s.length()&&s.charAt(i)!=' '){
                str.append(s.charAt(i));
                i++;
            }
          
            c++;
            if(c!=k){
                str.append(' ');
            }
            if(c==k){
                break;
            }
            else{
                i++;
            }
        }
        return str.toString();
    }
}