class Solution {
    public static int findmincap(int[] weights, int midcap){
        int d = 1;
        int load = 0;

        for(int i=0; i<weights.length; i++){
            if(load + weights[i] <= midcap){
                load += weights[i];
            }else{
                d++;
                load = weights[i];
            }
        }
        return d;
    }
    public int shipWithinDays(int[] weights, int days) {
        int mincap = 0;
        int maxcap = 0;
        for(int i=0; i<weights.length; i++){
            if(mincap < weights[i]){
                mincap = weights[i];
            }
        }
        for(int i=0; i<weights.length; i++){
            maxcap += weights[i];
        }

        while(mincap <= maxcap){
            int midcap = (mincap + maxcap) / 2;

            int daysreq = findmincap(weights, midcap);

            if(daysreq <= days){
                maxcap = midcap - 1;
            }else{
                mincap = midcap + 1;
            }
        }
        return mincap;
    }
}