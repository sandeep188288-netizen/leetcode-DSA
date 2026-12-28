class Solution {
    public int minLights(int[] lights) {
        int n = lights.length, ans = 0, cnt = 0;
        int[] d = new int[n];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                d[l]++;
                if (r + 1 < n) d[r + 1]--;
            }
        }

        int s = 0;
        for (int x : d) {
            s += x;
            if (s == 0) cnt++;
            else {
                ans += (cnt + 2) / 3;
                cnt = 0;
            }
        }

        return ans + (cnt + 2) / 3;
    }
}