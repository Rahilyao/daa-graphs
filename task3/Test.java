public class Test {
    static void check(boolean expected, int n, int[][] p) {
        if (new Solution().canFinish(n, p) != expected) throw new AssertionError("n = " + n);
    }

    public static void main(String[] args) {
        check(true, 4, new int[][]{{1,0},{2,0},{3,1},{3,2}});
        check(false, 4, new int[][]{{1,0},{2,1},{3,2},{1,3}});
        check(true, 1, new int[][]{});
        check(true, 3, new int[][]{});
        check(false, 1, new int[][]{{0,0}});
        check(true, 4, new int[][]{{1,0},{3,2}});
        System.out.println("Task 3: all tests passed");
    }
}
