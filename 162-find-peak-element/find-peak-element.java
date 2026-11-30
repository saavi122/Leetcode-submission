class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        int low = 0, high = n-1;
        while(low <= high){
            int mid = low + (high - low)/2;
            int l = (mid == 0) ? Integer.MIN_VALUE : nums[mid-1];
            int h = (mid == n-1) ? Integer.MIN_VALUE : nums[mid+1];

            if(nums[mid] > l && nums[mid] > h) return mid;
            else if(nums[mid] < h) low = mid+1;
            else high = mid-1;
        }
        return low;
    }
}