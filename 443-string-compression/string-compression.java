class Solution {
    public int compress(char[] chars) {
        int count=1;
        int k=0;
        for(int i=0;i<=chars.length-1;i++){
            if(i == chars.length - 1 || chars[i]!=chars[i+1]){
                if(count==1)chars[k++]=chars[i];
                else {
                    chars[k++]=chars[i];
                    char[] b=Integer.toString(count).toCharArray();
                    int j=0;
                    while(j<b.length){
                        chars[k++]=b[j++];
                    }
                }
                count=1;
            }
            else count++;
        }
        return k;
    }
}