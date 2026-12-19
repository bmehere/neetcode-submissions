class Solution {
    public int maxArea(int[] heights) {

        int mostWater = Integer.MIN_VALUE;

        int i = 0, j = heights.length -1;
        while(i< j){
            mostWater = Math.max(mostWater, Math.min(heights[i],heights[j]) * (j-i));
            if(heights[i] < heights[j]){
                i++;
            }
            else
            {
                j--;
            }
        }
        return mostWater;
    }
}
