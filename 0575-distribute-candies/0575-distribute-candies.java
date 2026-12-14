class Solution {
    public int distributeCandies(int[] candyType) {
     HashSet<Integer> v = new HashSet<>();
     for(int i=0;i<candyType.length;i++){
        v.add(candyType[i]);
     }
     int k = v.size();
     int n = candyType.length/2;
     int min = Math.min(k,n);
     return min;
    }
}