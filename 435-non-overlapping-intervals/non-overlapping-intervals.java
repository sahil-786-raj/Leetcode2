class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);

        int maxact = 0;
        int lastend = intervals[0][1];

        for(int i=1; i<intervals.length; i++){
            int start = intervals[i][0];
            if(start >= lastend){
                lastend = intervals[i][1];
            }else{
                maxact++;
            }
        }

        return maxact;
    }
}