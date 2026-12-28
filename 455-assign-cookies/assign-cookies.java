class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i=0;
        int k=0;
        int count=0;
        while(i<s.length){
            if(s[i]>=g[k]){
                k++;
                i++;
                count++;
            }
            else{
                i++;
            }
            if(k==g.length)break;
        } 
        return count;  
    }
}