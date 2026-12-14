class Solution {
    public int repeatedNTimes(int[] nums) {
        HashSet<Integer> v = new HashSet<>();
     for(int i=0;i<nums.length;i++){
        if(!v.add(nums[i])){
            return nums[i];
        }
     }
     return 9;
    }   
}