class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        String  b = x+"";
        ArrayList<Integer> v = new ArrayList<>();
        for(int i=0;i<words.length;i++){
            if(words[i].contains(b)){
                v.add(i);
            }
        }
        return v;
    }
}