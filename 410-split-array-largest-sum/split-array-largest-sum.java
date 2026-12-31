class Solution {

    public static int findsubarrays(int[] nums, int mid) {

        int subarrays = 1;
        int sum = 0;

        for(int i = 0; i < nums.length; i++) {

            if(sum + nums[i] <= mid) {
                sum += nums[i];
            }
            else {
                subarrays++;
                sum = nums[i];
            }
        }

        return subarrays;
    }

    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        for(int i = 0; i < nums.length; i++) {
            low = Math.max(low, nums[i]);
            high += nums[i];
        }

        while(low <= high) {

            int mid = (high + low) / 2;

            int reqsubarrays = findsubarrays(nums, mid);

            if(reqsubarrays <= k) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return low;
    }
}