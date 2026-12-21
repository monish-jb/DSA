class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[] a=new int[101];
        for(int i=0;i<nums.length;i++){
            a[nums[i]]++;
        }
        int max=0;
        for(int i=1;i<101;i++){
            if(a[i]>max)max=a[i];
        }
        int sum=0;
        for(int i=1;i<101;i++){
            if(a[i]==max)sum+=a[i];
        }
        return sum;
    }
}