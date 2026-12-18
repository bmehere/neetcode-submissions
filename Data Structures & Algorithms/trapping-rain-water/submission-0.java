class Solution {
    public int trap(int[] height) {

        int[] prefix = new int[height.length];
	     int[] suffix = new int[height.length];
	     
	        prefix[0] = height[0]; 

	        for(int i=1; i<height.length ; i++){
	            prefix[i] = prefix[i-1] > height[i] ? prefix[i-1] : height[i];
	        }
	        
	        suffix[height.length-1] = height[height.length-1];

	        for(int i=height.length-2; i>=0; i--){
	            suffix[i] = suffix[i+1] > height[i] ? suffix[i+1] : height[i];
	        }
	        
	        int trapW = 0;
	        
	        for(int i=0; i<height.length; i++) {
	        
	        trapW += Math.min(prefix[i], suffix[i])-height[i];
	        
	        }
	        
	        return trapW;
        
    }
}
