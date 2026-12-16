class Solution {
    public int splitArray(int[] nums, int k) {

        int low=0;
        int high=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            low=Math.max(low,nums[i]);
            high+=nums[i];
        }
        while(low<=high){
            int sum=0;
            int count=1;
            int mid=low+(high-low)/2;

            for(int j=0;j<n;j++){
                if(sum+nums[j]<=mid){
                    sum+=nums[j];
                    
                }else{
                    count++;
                    sum=nums[j];
                }
            }
            if(count<=k){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
return low;
        
    }
}