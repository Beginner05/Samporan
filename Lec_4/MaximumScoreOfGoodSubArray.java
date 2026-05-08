package Lec_4;

public class MaximumScoreOfGoodSubArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {1,4,3,7,4,5};
		sol(arr,3);
	}
	    public static int sol(int[] nums, int k) {
	        int n = nums.length;
	        int left = k;
	        int right = k;
	        int ans = nums[k];
	        int currMin = nums[k];
	        
	        while (left > 0 || right < n - 1) {
	            if ((left > 0 ? nums[left - 1]: 0) < (right < n - 1 ? nums[right + 1] : 0)) {
	                right++;
	                currMin = Math.min(currMin, nums[right]);
	            } else {
	                left--;
	                currMin = Math.min(currMin, nums[left]);
	            }
	            
	            ans = Math.max(ans, currMin * (right - left + 1));
	        }
	        
	        return ans;
	    }
	

}
