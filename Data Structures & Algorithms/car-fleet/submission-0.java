class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        double[] time = new double[n];

        for (int i = 0; i < n; i++) {
            time[i] = (double) (target - position[i]) / speed[i];
        }

        int fleets = 0;

        for (int i = 0; i < n; i++) {
            boolean isLeader = true;

            for (int j = 0; j < n; j++) {
                if (position[j] > position[i] && time[j] >= time[i]) {
                    isLeader = false;
                    break;
                }
            }

            if (isLeader) {
                fleets++;
            }
        }
        return fleets;
    }
}
