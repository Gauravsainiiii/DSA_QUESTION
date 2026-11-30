class Solution {
    public int minNumberOfFrogs(String croakOfFrogs) {
        if (croakOfFrogs.length() % 5 != 0) {
            return -1;
        }

        int[] count = new int[5]; 
        int activeFrogs = 0;
        int maxFrogs = 0;

        for (char ch : croakOfFrogs.toCharArray()) {
            int idx = "croak".indexOf(ch);
            if (idx == -1) return -1;

            if (idx == 0) {
                count[0]++;
                activeFrogs++;
                maxFrogs = Math.max(maxFrogs, activeFrogs);
            } else {
                if (count[idx - 1] == 0) {
                    return -1;
                }
                count[idx - 1]--;
                count[idx]++;
                if (idx == 4) {
                    activeFrogs--;
                }
            }
        }
        return activeFrogs == 0 ? maxFrogs : -1;
    }
}
