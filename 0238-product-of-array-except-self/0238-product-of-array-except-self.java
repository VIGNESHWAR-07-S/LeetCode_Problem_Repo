
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] v=new int[n];
        int l=1;
        for(int i=0;i<n;i++) {
            v[i]=l;
            l=l*nums[i];
        }
        int r=1;
        for(int i=n-1; i>=0;i--){
            v[i]=v[i]*r;
            r=r*nums[i];
        }
        return v;
    }
}
