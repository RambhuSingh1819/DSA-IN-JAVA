class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        int n = intervals.length;
        int i = 0;
        List<int[]> list = new ArrayList<>();
        while(i < n && intervals[i][1] < newInterval[0]){
            list.add(intervals[i]);
            i++;
        }
        int st = newInterval[0];
        int end = newInterval[1];

        while(i < n && intervals[i][0] <= end){
            st = Math.min(st,intervals[i][0]);
            end = Math.max(end,intervals[i][1]);
            i++;
        }
        list.add(new int[]{st,end});
        while( i < n){
            list.add(intervals[i++]);
        }
        return list.toArray(new int[list.size()][]);
        
    }
}