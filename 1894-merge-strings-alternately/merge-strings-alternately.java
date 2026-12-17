class Solution {
    public String mergeAlternately(String word1, String word2) {
        String merged="";
        int i=0;
        while(i<word1.length() && i<word2.length()){
            merged+=word1.charAt(i);
            merged+=word2.charAt(i);
            i++;
        }
        while(i<word1.length()){
            merged+=word1.charAt(i);
            i++;
        }
        while(i<word2.length()){
            merged+=word2.charAt(i);
            i++;
        }
        return merged;
    }
}