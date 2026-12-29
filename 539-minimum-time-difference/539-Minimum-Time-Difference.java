class Solution {
    public int findMinDifference(List<String> timePoints) {
         // Step 1: Handle duplicate time points
        if (timePoints.size() > 1440) {
            return 0;
        }

        // Step 2: Convert time into minutes
        List<Integer> minutes = new ArrayList<>();

        for (String time : timePoints) {

            String[] parts = time.split(":");

            int hours = Integer.parseInt(parts[0]);
            int mins = Integer.parseInt(parts[1]);

            minutes.add(hours * 60 + mins);
        }

        // Step 3: Sort the minutes
        Collections.sort(minutes);

        // Step 4: Find minimum adjacent difference
        int minDifference = Integer.MAX_VALUE;

        for (int i = 1; i < minutes.size(); i++) {

            int diff = minutes.get(i) - minutes.get(i - 1);

            minDifference = Math.min(minDifference, diff);
        }

        // Step 5: Handle circular difference
        int circularDiff = 1440 - minutes.get(minutes.size() - 1)
                                 + minutes.get(0);

        minDifference = Math.min(minDifference, circularDiff);

        return minDifference;
    }
}