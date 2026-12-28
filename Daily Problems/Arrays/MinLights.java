class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }
        int ans = 0;
        int coverage = 0;
        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            if (coverage == 0) {
                // Install additional bulb at i + 1
                ans++;
                // New bulb covers current position and next 2 positions
                coverage++;
                int right = Math.min(n - 1, i + 2);
                // Remove its coverage after right
                diff[right + 1]--;
            }
        }
        return ans;
    }
}
