class CountIntervals {
    // Stores disjoint intervals as start -> end
    private final TreeMap<Integer, Integer> intervals;
    private int totalCount;

    public CountIntervals() {
        this.intervals = new TreeMap<>();
        this.totalCount = 0;
    }

    public void add(int left, int right) {
        // Find the first interval whose start is >= left
        Map.Entry<Integer, Integer> entry = intervals.ceilingEntry(left);

        // If the preceding interval overlaps or touches [left, right], merge with it
        if (entry == null || entry.getKey() > right) {
            Map.Entry<Integer, Integer> prev = intervals.floorEntry(left);
            if (prev != null && prev.getValue() >= left - 1) {
                entry = prev;
            }
        } else {
            Map.Entry<Integer, Integer> prev = intervals.lowerEntry(left);
            if (prev != null && prev.getValue() >= left - 1) {
                entry = prev;
            }
        }

        int newLeft = left;
        int newRight = right;

        // Merge all overlapping or adjacent intervals
        while (entry != null && entry.getKey() <= newRight + 1) {
            int start = entry.getKey();
            int end = entry.getValue();

            newLeft = Math.min(newLeft, start);
            newRight = Math.max(newRight, end);

            totalCount -= (end - start + 1);
            intervals.remove(start);

            entry = intervals.ceilingEntry(newLeft);
        }

        intervals.put(newLeft, newRight);
        totalCount += (newRight - newLeft + 1);
    }

    public int count() {
        return totalCount;
    }
}