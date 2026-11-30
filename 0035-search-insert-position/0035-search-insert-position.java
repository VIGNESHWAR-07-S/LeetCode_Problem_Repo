class Solution {
    public int searchInsert(int[] nums, int target) {
        int b = nums.length ;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                return i;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]>target){
                return i;
                
            }
        }
        return b;
    }
}