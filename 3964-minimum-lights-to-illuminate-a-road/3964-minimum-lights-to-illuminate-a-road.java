
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Greedy placement
        int count = 0;
        int coverage = 0;
        int extraRight = -1;

        for (int i = 0; i < n; i++) {

            coverage += diff[i];

            // Position already visible
            if (coverage > 0 || i <= extraRight) {
                continue;
            }

            // Install bulb at farthest possible position
            int pos = Math.min(i + 1, n - 1);

            count++;

            // Rightmost position covered by new bulb
            extraRight = Math.min(n - 1, pos + 1);
        }

        return count;
    }
}
