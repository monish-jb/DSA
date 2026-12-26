class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int i=0;
        int m=mat.length;
        int n=mat[0].length;
        int[] a=new int[m*n];
        int k=0;
        int top=0;
        int bottom=0;
        while(i<m+n-1){
            if(i%2==0){
                top=Math.min(i,m-1);
                bottom=i-top;
                while(top>=0 && bottom < n){
                    a[k++]=mat[top][bottom];
                    top--;
                    bottom++;
                }
            }
            else{
                bottom=Math.min(i,n-1);
                top=i-bottom;
                while(top < m && bottom>=0){
                    a[k++]=mat[top][bottom];
                    bottom--;
                    top++;
                }
            }
            i++;
        }
        return a;
    }
}