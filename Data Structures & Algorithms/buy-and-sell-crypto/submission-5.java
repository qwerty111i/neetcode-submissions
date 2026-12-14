class Solution {
    public int maxProfit(int[] prices) {
        int currMax = 0;
        int lowestSeen = Integer.MAX_VALUE;

        for (int price : prices) {
            lowestSeen = Math.min(lowestSeen, price);

            currMax = Math.max(currMax, price - lowestSeen);
        }

        return currMax;
    }
}
