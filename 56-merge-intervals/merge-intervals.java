class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        List<int[]> list = new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> a[0] != b[0]
            ? Integer.compare(a[0], b[0])
            : Integer.compare(a[1], b[1]));
        int stTime = intervals[0][0];
        int endTime = intervals[0][1];
        for(int i = 1 ; i < n; i++){
            int st = intervals[i][0];
            int end = intervals[i][1];
            if(st <= endTime){
                endTime = Math.max(end,endTime);
            }else{
                list.add(new int[]{stTime,endTime});
                stTime = st;
                endTime = end;
            } 
        }
        list.add(new int[]{stTime,endTime});
        return list.toArray(new int[list.size()][]);
    }
}