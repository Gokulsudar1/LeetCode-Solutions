class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int re = 0;
        int mi = 0;
        for(int i = 1; i <= n*n; i++) {
            int count = 0;

            for(int r = 0; r < n; r++) {
                for(int c = 0; c < n; c++) {
                    if(grid[r][c] == i) {
                        count++;
                    }
                }
            }

            if(count == 2) {
                re = i;
            }
            if(count == 0) {
                mi = i;
            }
        }
        return new int[]{re, mi};
    }
}