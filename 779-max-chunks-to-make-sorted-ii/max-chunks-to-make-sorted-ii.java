
class Solution {
    public int maxChunksToSorted(int[] arr) {
        int n = arr.length;

        int chunks = 1;

        int[] max_p = new int[n];
        int[] min_s = new int[n];

        max_p[0] = arr[0];

        for (int i = 1; i < n; i++) {
            max_p[i] = Math.max(max_p[i - 1], arr[i]);
        }

        
        min_s[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            min_s[i] = Math.min(min_s[i + 1], arr[i]);
        }

        
        for (int i = 0; i < n - 1; i++) {
            if (max_p[i] <= min_s[i + 1]) {
                chunks++;
            }
        }

        return chunks;
    }
}
