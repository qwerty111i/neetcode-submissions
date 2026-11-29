class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> prereqMap = new HashMap<>();
        int[] unlockedCourses = new int[numCourses];

        for (int[] prereq : prerequisites) {
            int prereqCourse = prereq[1];
            int courseUnlocked = prereq[0];

            List<Integer> currCourses = prereqMap.getOrDefault(prereqCourse, new ArrayList<>());
            currCourses.add(courseUnlocked);
            prereqMap.put(prereqCourse, currCourses);

            unlockedCourses[courseUnlocked]++;
        }

        int takenCourses = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (unlockedCourses[i] == 0) queue.offer(i);
        }

        while (queue.size() > 0) {
            int newCourse = queue.poll();
            takenCourses++;

            List<Integer> newCourses = prereqMap.getOrDefault(newCourse, new ArrayList<>());
            for (int i = 0; i < newCourses.size(); i++) {
                unlockedCourses[newCourses.get(i)]--;
                if (unlockedCourses[newCourses.get(i)] == 0) queue.offer(newCourses.get(i));
            }
        }

        return takenCourses == numCourses ? true : false;
    }
}
