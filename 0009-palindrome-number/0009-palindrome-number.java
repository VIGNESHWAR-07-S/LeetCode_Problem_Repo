class Solution {
    public boolean isPalindrome(int x) {
        int b =(x+"").length();
        int r =0;
        int or = x;
        if(x>=0){
            for(int i=1;i<=b;i++){
                int m = x%10;
                r = r*10 + m;
                x=x/10;
            }
            if(or==r){
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }
}