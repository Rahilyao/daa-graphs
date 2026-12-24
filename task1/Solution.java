import java.util.*;

class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '1') continue; 

                islands++; 
                grid[r][c] = '0';
                Queue<int[]> queue = new ArrayDeque<>();
                queue.add(new int[]{r, c});

                while (!queue.isEmpty()) {   
                    int[] cell = queue.poll();
                    for (int[] d : dirs) {
                        int x = cell[0] + d[0], y = cell[1] + d[1];
                        if (x >= 0 && x < rows && y >= 0 && y < cols && grid[x][y] == '1') {
                            grid[x][y] = '0'; 
                            queue.add(new int[]{x, y});
                        }
                    }
                }
            }
        }
        return islands;
    }
}

public class Test {
    static void check(int expected, String... rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        if (new Solution().numIslands(g) != expected) throw new AssertionError(String.join(",", rows));
    }

    public static void main(String[] args) {
        check(3, "11000", "10011", "00101", "00000");
        check(0, "000", "000");
        check(1, "111", "111");
        check(2, "10", "01");
        System.out.println("Task 1: all tests passed");
    }
}
