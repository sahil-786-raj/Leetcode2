class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n = arr.length;
        int s = 0;
        int e = n-1;

        while(s <= e){
            int mid = (s+e) / 2;    
            int midval = arr[mid];
            int missing = midval-(mid+1);

            if(missing < k){
                s = mid + 1;
            }else {
                e = mid - 1;
            }
        }

        return s + k;
    }
}