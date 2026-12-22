class Solution {
    static class Info implements Comparable<Info>{  
        int start;
        int end;

        public Info(int start, int end){
            this.start = start;
            this.end = end;
        }

        @Override
        public int compareTo(Info f2){
            return this.end - f2.end;
        }
    }
    public int eraseOverlapIntervals(int[][] intervals) {
        PriorityQueue<Info> pq = new PriorityQueue<>();

        for(int i=0; i<intervals.length; i++){
            pq.add(new Info(intervals[i][0], intervals[i][1]));
        }

        int maxact = 0;
        Info first = pq.poll();
        int lastend = first.end;

        while(!pq.isEmpty()){
            Info curr = pq.poll();
            if(curr.start >= lastend){
                lastend = curr.end;
            }else{
                maxact++;
            }
        }

        return maxact;
    }
}