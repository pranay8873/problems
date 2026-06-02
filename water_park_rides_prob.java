public class water_park_rides_prob {
    {
        public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
            int n = landStartTime.length;
            int m = waterStartTime.length;

            // 1. Find the earliest possible finish time for the first ride in each category
            int minLandEnd = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                minLandEnd = Math.min(minLandEnd, landStartTime[i] + landDuration[i]);
            }
        //.....

            int minWaterEnd = Integer.MAX_VALUE;
            for (int j = 0; j < m; j++) {
                minWaterEnd = Math.min(minWaterEnd, waterStartTime[j] + waterDuration[j]);
            }

            int result = Integer.MAX_VALUE;

            // 2. Scenario: Land Ride -> Water Ride
            // We use the best land ride possible (minLandEnd) and try every water ride
            for (int j = 0; j < m; j++) {
                int finish = Math.max(minLandEnd, waterStartTime[j]) + waterDuration[j];
                result = Math.min(result, finish);
            }

            // 3. Scenario: Water Ride -> Land Ride
            // We use the best water ride possible (minWaterEnd) and try every land ride
            for (int i = 0; i < n; i++) {
                int finish = Math.max(minWaterEnd, landStartTime[i]) + landDuration[i];
                result = Math.min(result, finish);
            }

            return result;
        }

}
