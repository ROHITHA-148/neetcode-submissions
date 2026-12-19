class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod=1;
        int count=0;
        int[] result=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
            prod=prod*nums[i];
            }
            if(nums[i]==0){
                count++;
            }
        }
        if(count>1){
            for(int i=0;i<nums.length;i++){
                result[i]=0;
            }
            return result;
        }
        else if(count==1){
            for(int i=0;i<nums.length;i++){
                if(nums[i]==0){
                    result[i]=prod;
                }
                else{
                    result[i]=0;
                }
            }
            return result;
        }
        else if(count==0){
            for(int i=0;i<nums.length;i++){
               result[i]=prod/nums[i];
            }
            return result;
        }
         return result;
    }
   
}  
