class Solution {
    public static long findbananasperhour(int[] piles, int midbanana){
        long reqhr = 0;
        for(int i=0; i<piles.length; i++){
            double num = (double) piles[i] / midbanana;
            reqhr += (long)Math.ceil(num);
        }
        return reqhr;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int minbanana = 1;
        int maxbanana = 0;

        for(int i=0; i<piles.length; i++){
            if(maxbanana < piles[i]){
                maxbanana = piles[i];
            }
        }

        while(minbanana <= maxbanana){
            int midbanana = (minbanana + maxbanana) / 2;

            long reqbanperhr = findbananasperhour(piles, midbanana);

            if(reqbanperhr <= h){
                maxbanana = midbanana - 1;
            }else{
                minbanana = midbanana + 1;
            }
        }
        return minbanana;
    }
}