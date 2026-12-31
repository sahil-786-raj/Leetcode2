class Solution {
    public static int findmaxproduct(int[] quantities, int midprod) {
        int noofstore = 0;

        for(int i = 0; i < quantities.length; i++) {
            if(quantities[i] > midprod) {
                noofstore += (quantities[i] + midprod - 1) / midprod;
            }
            else {
                noofstore++;
            }
        }

        return noofstore;
    }
    public int minimizedMaximum(int n, int[] quantities) {
        int minprod = 1;
        int maxprod = 0;

        for(int i=0; i<quantities.length; i++){
            if(maxprod < quantities[i]){
                maxprod = quantities[i];
            }
        }

        while(minprod <= maxprod){
            int midprod = (minprod + maxprod) / 2;

            int reqprodperstore = findmaxproduct(quantities, midprod);

            if(reqprodperstore <= n) {
                maxprod = midprod - 1;
            }
            else {
                minprod = midprod + 1;
            }
        }

        return minprod;
    }
}