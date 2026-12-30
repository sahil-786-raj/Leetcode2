class Solution {
    public static boolean findminday(int[] bloomDay, int middy, int m, int k){
        int count = 0;
        int bouquets = 0;
        for(int i=0; i<bloomDay.length; i++){
            if(bloomDay[i] <= middy){
                count++;

                if(count == k) {
                    bouquets++;
                    count = 0;
                }
            }else{
                count = 0;
            }

            if(bouquets >= m) {
                return true;
            }
        }
        return false;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        long mk = (long)m*k;
        if(mk > bloomDay.length){
            return -1;
        }
        int mindy =  Integer.MAX_VALUE;
        int maxdy = 0;

        for(int i=0; i<bloomDay.length; i++){
            if(mindy > bloomDay[i]){
                mindy = bloomDay[i];
            }
        }

        for(int i=0; i<bloomDay.length; i++){
            if(maxdy < bloomDay[i]){
                maxdy = bloomDay[i];
            }
        }

        while(mindy <= maxdy){
            int middy = (mindy + maxdy) / 2;

            if(findminday(bloomDay, middy, m, k)){
                maxdy = middy - 1;
            }else{
                mindy = middy + 1;
            }
        }
        return mindy;
    }
}