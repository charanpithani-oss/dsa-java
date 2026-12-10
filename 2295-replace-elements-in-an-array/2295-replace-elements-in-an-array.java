class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
   HashMap<Integer,Integer> map= new HashMap<>();
   for(int i=0;i<nums.length;i++){
    map.put(nums[i],i);
   }
   for(int j=0;j<operations.length;j++){
    int old=operations[j][0];
    int newvalue=operations[j][1];
    int index=map.get(old);
    nums[index]=newvalue;
    map.remove(old);
            map.put(newvalue, index);
   }
return nums;
        
    }
}