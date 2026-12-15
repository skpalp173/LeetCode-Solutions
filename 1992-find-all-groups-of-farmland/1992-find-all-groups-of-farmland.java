
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Check top-left corner
                if (land[i][j] == 1 &&
                    (i == 0 || land[i-1][j] == 0) &&
                    (j == 0 || land[i][j-1] == 0)) {

                    // Find bottom row
                    int r = i;
                    while (r < m && land[r][j] == 1) {
                        r++;
                    }

                    // Find right column
                    int c = j;
                    while (c < n && land[i][c] == 1) {
                        c++;
                    }

                    ans.add(new int[]{
                        i, j, r - 1, c - 1
                    });
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
