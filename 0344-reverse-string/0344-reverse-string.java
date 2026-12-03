class Solution {
    public void reverseString(char[] s) {
    char[] b = new char[s.length];
    int v = 0;
    for(int i = s.length-1;i>=0;i--){
        b[i]=s[v];
        v++;
    }
    for(int i=0;i<s.length;i++){
        s[i]=b[i];
    }
}
}