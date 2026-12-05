class Solution {
    public int findMin(int[] nums) {
        int s = Integer.MAX_VALUE;
        for(int i : nums){
            if(i<s){
                s=i;
            }
        }
        return s;
    }
}