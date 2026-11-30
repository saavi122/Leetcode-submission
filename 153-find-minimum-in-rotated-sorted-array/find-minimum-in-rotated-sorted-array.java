class Solution {
    public int findMin(int[] nums) {
        int n = nums.length-1;
        int low = 0;
        int high = n;
        int num = nums[n];
        while(low <= high){
            int mid = low+(high-low)/2;
            if(nums[mid] > num) low = mid+1;
            else high = mid-1;
        }
        return nums[low];
    }
}