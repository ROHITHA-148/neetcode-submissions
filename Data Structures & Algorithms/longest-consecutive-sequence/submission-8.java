class Solution {
    int result=0;
    public int longestConsecutive(int[] nums) {
        int left=0;
        int dup=0;
        Arrays.sort(nums);
        for(int right=0;right<nums.length;right++){
            if(right-1>=0 && nums[right]-nums[right-1]>1){
                left=right;
                dup=0;
            }
            if(right-1>=0 && nums[right]-nums[right-1]==0){
                dup++;
            }
            result=Math.max(right-left+1-dup,result);
        
        }
        if(result==0){
            return nums.length;
        }
        return result;
    }
}
