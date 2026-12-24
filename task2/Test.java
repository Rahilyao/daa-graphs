public class Test {
    static void check(int expected, int[][] g) {
        if (new Solution().orangesRotting(g) != expected) throw new AssertionError("expected " + expected);
    }

    public static void main(String[] args) {
        check(2, new int[][]{{2,1,1,0},{1,1,0,1},{0,1,1,2}});
        check(4, new int[][]{{2,1,1},{1,1,0},{0,1,1}});
        check(-1, new int[][]{{2,1,1},{0,1,1},{1,0,1}});
        check(0, new int[][]{{0,2}});
        check(0, new int[][]{{0}});
        check(-1, new int[][]{{1}});
        System.out.println("Task 2: all tests passed");
    }
}
