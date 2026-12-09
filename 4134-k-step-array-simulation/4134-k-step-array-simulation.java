class Solution {
    public int[] simulateArray(int[] nums, int k) {
        
        while(k-->0){
            int[] upd=nums.clone();
            for(int i=0;i<nums.length;i++){
               if(i>0&&nums[i]>nums[i-1]){
                upd[i]++;
               }
               if(i<nums.length-1&&nums[i]<=nums[i+1]){
                upd[i]--;
               }
            }
            nums=upd;
        }
        return nums;
    }
}