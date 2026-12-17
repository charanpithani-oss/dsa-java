class Solution {
    public int findPeakElement(int[] nums) {
        int index=0;
        int peak=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i-1]){
                peak=Math.max(peak,nums[i]);
                index=i;
            }
        }

        return index;
    }
}