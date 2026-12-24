import java.util.*;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        int[] indegree = new int[numCourses];

        for (int[] p : prerequisites) {            // p = [course, before]
            graph.get(p[1]).add(p[0]);             // edge: before -> course
            indegree[p[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) queue.add(i);
        }

        int taken = 0;
        while (!queue.isEmpty()) {
            int current = queue.poll();
            taken++;
            for (int next : graph.get(current)) {
                indegree[next]--;                  // one prerequisite is done
                if (indegree[next] == 0) queue.add(next);
            }
        }
        return taken == numCourses;                // false means there is a cycle
    }
}
