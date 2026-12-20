import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> list = new ArrayList<>();

        for (int[] interval : intervals) {

            if (list.isEmpty() || list.get(list.size()-1)[1] < interval[0]) {
                list.add(interval);
            }
            else {
                list.get(list.size()-1)[1] =
                    Math.max(list.get(list.size()-1)[1], interval[1]);
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna