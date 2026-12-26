class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int i = 0;
        int n  = intervals.length;
        int j = 0;
        int[][] res = new int[n+1][2];

        // identify the left intervals whhich are not overlapping 
        while( i < n && intervals[i][1] < newInterval[0]){
            res[j++] = intervals[i];
            i++;
        }

        // identify the middle part which is overlapping
        while( i < n && intervals[i][0] <= newInterval[1]){
            newInterval[0] = Math.min( newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max( newInterval[1], intervals[i][1]);
            i++;
        }

        res[j++] = newInterval;

        // add the remaining right part ( non overlapping intervals)
        while( i < n){
            res[j++] = intervals[i];
            i++;
        }

        return Arrays.copyOf(res, j);
    }
}