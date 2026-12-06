class Solution {
    public int tallestBillboard(int[] rods) {

        int sum = 0;

        for(int x : rods) {
            sum += x;
        }

        int[] dp = new int[sum + 1];

        Arrays.fill(dp, -1);

        dp[0] = 0;

        for(int x : rods) {

            int[] curr = dp.clone();

            for(int diff = 0; diff <= sum - x; diff++) {

                if(dp[diff] == -1) continue;

                //  Add rod to taller tower
                curr[diff + x] = Math.max(
                    curr[diff + x],
                    dp[diff]
                );

                // Add rod to shorter tower
                int newDiff = Math.abs(diff - x);

                int newHeight = dp[diff] + Math.min(diff, x);

                curr[newDiff] = Math.max(
                    curr[newDiff],
                    newHeight
                );
            }

            dp = curr;
        }

        return dp[0];
    }
}