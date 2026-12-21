class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int result=0;
        for(int i=0;i<piles.length;i++){
            result=Math.max(result,piles[i]);
        }
        int left=1;
        int right=result;
        while(left<right){
            int mid=left+(right-left)/2;
            int totalhours=0;
            for(int i=0;i<piles.length;i++){
              totalhours=totalhours+(piles[i]+mid-1)/mid;
            }
            if(totalhours<=h){
                right=mid;
                result=Math.min(result,mid);
            }
            else{
                left=mid+1;
            }

       }
       return result; 
    }
}
