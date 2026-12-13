class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> flightMap = new HashMap<>();
        for (int[] flight : flights) {
            List<int[]> flightList = flightMap.getOrDefault(flight[0], new ArrayList<>());
            flightList.add(new int[]{flight[1], flight[2]});
            flightMap.put(flight[0], flightList);
        }

        int[] lowestCostArr = new int[n];
        for (int i = 0; i < lowestCostArr.length; i++) {
            lowestCostArr[i] = Integer.MAX_VALUE;
        }

        Deque<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{src, 0});

        int lowestCost = Integer.MAX_VALUE;
        int currSize = queue.size();
        for (int i = 0; i <= k; i++) {
            while (currSize > 0) {
                int[] currStop = queue.poll();
                List<int[]> nextFlights = flightMap.get(currStop[0]);

                if (nextFlights != null) {
                    for (int[] nextFlight : nextFlights) {
                        int nextCost = currStop[1] + nextFlight[1];

                        if (nextFlight[0] == dst && nextCost < lowestCost) {
                            lowestCost = nextCost;
                        } else if (nextCost < lowestCost && nextCost < lowestCostArr[nextFlight[0]]) {
                            lowestCostArr[nextFlight[0]] = nextCost;
                            queue.offer(new int[]{nextFlight[0], nextCost});
                        }
                    }
                }

                currSize--;
            }
            currSize = queue.size();
        }

        return lowestCost == Integer.MAX_VALUE ? -1 : lowestCost;
    }
}
