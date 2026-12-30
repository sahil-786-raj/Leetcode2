class Solution {
    public static int findsmalldiv(int[] nums, int midthres){
        int ans = 0;

        for(int i=0; i<nums.length; i++){
            ans += (nums[i] + midthres - 1) / midthres;
        }
        return ans;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int minthres = 1;
        int maxthres = 0;

        for(int i=0; i<nums.length; i++){
            if(maxthres < nums[i]){
                maxthres = nums[i];
            }
        }

        while(minthres <= maxthres){
            int midthres = (minthres + maxthres) / 2;

            int reqsumdiv = findsmalldiv(nums, midthres);

            if(reqsumdiv <= threshold){
                maxthres = midthres - 1;
            }else{
                minthres = midthres + 1;
            }
        }
        return minthres;
    }
}