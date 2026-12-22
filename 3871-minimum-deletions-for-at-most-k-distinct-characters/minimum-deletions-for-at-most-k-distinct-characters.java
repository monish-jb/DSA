class Solution {
    public int minDeletion(String s, int k) {
        int[] a=new int[26];
        int dist = 0;
        for(char b:s.toCharArray()){
            if(a[b-'a']==0)dist++;
            a[b-'a']++;
        }
        Arrays.sort(a);
        int i=0;
        while(a[i]==0)i++;
        if(dist-k<=0)return 0;
        int min=0;
        while(dist>k){
            min+=a[i++];
            dist--;
        }
        return min;
    }
}