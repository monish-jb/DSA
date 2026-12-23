class Solution {
    public int[] productExceptSelf(int[] nums) {
        int psum=1;
        int ssum=1;
        int[] ans=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]=psum;
            psum*=nums[i];
        }
        for(int j=nums.length-1;j>=0;j--){
            ans[j]*=ssum;
            ssum*=nums[j];
        }
        return ans;
    }
}