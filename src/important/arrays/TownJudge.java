package important.arrays;

public class TownJudge {
    public int findJudge(int n, int[][] trust) {
        // Edge case: if there's only one person, they are the judge
        if (n == 1) {
            return 1;
        }

        // Arrays to track trust counts
        int[] trustCounts = new int[n + 1];
        int[] trustedByOthers = new int[n + 1];

        for (int[] t : trust) {
            int a = t[0]; // a trusts        // Populate trust data

            int b = t[1]; // b is trusted
            trustCounts[b]++;
            trustedByOthers[a]++;
        }

        // Find the town judge
        for (int i = 1; i <= n; i++) {
            if (trustCounts[i] == n - 1 && trustedByOthers[i] == 0) {
                return i;
            }
        }

        // No judge found
        return -1;
    }

    public static void main(String[] args) {
        TownJudge solution = new TownJudge();

        // Example 1
        int n1 = 3;
        int[][] trust1 = {{1, 3}, {2, 3}};
        System.out.println(solution.findJudge(n1, trust1)); // Output: 3

        // Example 2
        int n2 = 3;
        int[][] trust2 = {{1, 3}, {2, 3}, {3, 1}};
        System.out.println(solution.findJudge(n2, trust2)); // Output: -1

        // Example 3
        int n3 = 3;
        int[][] trust3 = {{1, 2}, {2, 3}};
        System.out.println(solution.findJudge(n3, trust3)); // Output: -1

        // Example 4
        int n4 = 1;
        int[][] trust4 = {};
        System.out.println(solution.findJudge(n4, trust4)); // Output: 1
    }
}

