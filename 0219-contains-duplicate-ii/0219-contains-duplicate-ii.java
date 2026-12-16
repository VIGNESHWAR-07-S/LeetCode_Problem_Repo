class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
      HashSet<Integer> v = new HashSet<>();
      for(int i=0;i<nums.length;i++){
        if(v.contains(nums[i])){
            return true;
        }
        v.add(nums[i]);
           if(v.size()>k){
            v.remove(nums[i-k]);
            } 
      }
      return false;  
    }
}