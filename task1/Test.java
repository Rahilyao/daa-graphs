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
