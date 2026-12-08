class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> s = new HashSet<>();

        while(n!=1 && !s.contains(n)) {
            s.add(n);
            int m=0;

            while(n!=0) {
                int k=n%10;
                m =m+(k*k);
                n =n/10;
            }

            n=m;
        }
        return n==1;
    }
}