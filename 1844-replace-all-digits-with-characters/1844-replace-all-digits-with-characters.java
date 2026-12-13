class Solution {
    public String replaceDigits(String s) {
     char[] v = s.toCharArray();
     for(int i=1;i<s.length();i+=2){
        int d = v[i]-'0';
        v[i]= (char) (v[i-1]+d);
     }  
     return new String(v);
    }
}