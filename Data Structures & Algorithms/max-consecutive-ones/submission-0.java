class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int currcount = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]==1){
                currcount++;
                max = Math.max(max,currcount);
            }
            else{
                currcount = 0;
            }
        }
        return max;
        
    }
}