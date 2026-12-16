class Solution {
    public int maxArea(int[] heights) {
        int left=0;
        int maxArea=0;
        int right=heights.length-1;
        while(left<right){
            int minheight=Math.min(heights[left],heights[right]);
            int area=minheight*(right-left);
            maxArea=Math.max(area,maxArea);
            if(heights[left]<heights[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxArea;
    }
}
