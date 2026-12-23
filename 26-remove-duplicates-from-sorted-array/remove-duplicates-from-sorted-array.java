class Solution {
    public int removeDuplicates(int[] nums) {
        ArrayList<Integer> list =new ArrayList();
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(!list.contains(nums[i])){
                list.add(nums[i]);
                k++;
            }
        }
        Collections.sort(list);
        for(int i=0;i<k;i++){
            nums[i]=list.get(i);
        }
        return k;
    }
}