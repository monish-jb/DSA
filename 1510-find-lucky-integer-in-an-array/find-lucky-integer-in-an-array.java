class Solution {
    public int findLucky(int[] arr) {
        int[] a=new int[500];
        for(int i=0;i<arr.length;i++){
            a[arr[i]-1]++;
        }
        int max=0;
        for(int i=0;i<arr.length;i++){
            if(a[arr[i]-1]==arr[i])max=Math.max(max,arr[i]);
        }
        return max==0?-1:max;
    }
}