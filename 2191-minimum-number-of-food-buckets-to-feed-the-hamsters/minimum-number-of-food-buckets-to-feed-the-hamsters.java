class Solution {
    public int minimumBuckets(String hamsters) {
        int i=0;
        int ncount=0;
        char[] a=hamsters.toCharArray();
        while(i<hamsters.length()){
            if(a[i]=='H'){
                if(i>0 && a[i-1]=='B'){i++;continue;}
                if (i+1 < hamsters.length() && a[i+1] == '.') {
                    a[i+1] = 'B';
                    ncount++;
                }
                else if (i > 0 && a[i-1] == '.') {
                    a[i-1] = 'B';
                    ncount++;
                }
                else return -1;
            }
            i++;
        }
        return ncount;
    }
}