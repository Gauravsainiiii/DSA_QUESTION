class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int activeLights = 0;
        int unlitStreak = 0;
        int addedBulbs = 0;

        for (int i = 0; i < n; i++) {
            activeLights += diff[i];

            if (activeLights == 0) {
                unlitStreak++;
            } else {
                addedBulbs += (unlitStreak + 2) / 3;
                unlitStreak = 0;
            }
        }
        addedBulbs += (unlitStreak + 2) / 3;

        return addedBulbs;
    }
}
