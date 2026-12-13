class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length()-1;i=i+2){
            
            str.append(s.charAt(i));
            int num=s.charAt(i+1)-'0';
            str.append((char)(num+s.charAt(i)));
            
        
        }
        if (s.length() % 2 != 0) {
            str.append(s.charAt(s.length() - 1));
        }
        return str.toString();
    }  
}