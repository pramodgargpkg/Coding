//problem - https://leetcode.com/problems/rotting-oranges/
//submission - https://leetcode.com/submissions/detail/633873685/
package Leetcode;

import java.util.LinkedList;
import java.util.Queue;

public class RottingOranges {
    public class Pair {
        int row;
        int column;

        Pair(int r, int c) {
            this.row = r;
            this.column = c;
        }
    }

    public int orangesRotting(int[][] grid) {
        Queue<Pair> rottenOranges = new LinkedList<>();
        Pair[] dirs = new Pair[4];
        dirs[0] = new Pair(0, 1);
        dirs[1] = new Pair(0, -1);
        dirs[2] = new Pair(1, 0);
        dirs[3] = new Pair(-1, 0);
        int countRotten = 0;
        int countFresh = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    countFresh++;
                } else if (grid[i][j] == 2) {
                    countRotten++;
                    rottenOranges.add(new Pair(i, j));
                }
            }
        }

        if (countFresh == 0) {
            return -1;
        }
        if (countRotten == 0) {
            return 0;
        }

        int newRotten = 0;
        int minutes = 0;
        while (!rottenOranges.isEmpty()) {
            int size = rottenOranges.size();
            for (int i = 0; i < size; i++) {
                Pair currentRotten = rottenOranges.poll();
                for (Pair dir : dirs) {
                    int r = currentRotten.row + dir.row;
                    int c = currentRotten.column + dir.column;
                    if (r >= 0 && c >= 0 && r < grid.length && c < grid[0].length) {
                        if (grid[r][c] == 1) {
                            rottenOranges.add(new Pair(r, c));
                            grid[r][c] = 2;
                            newRotten++;
                        }
                    }
                }
            }
            minutes++;
        }
        return newRotten == countFresh ? minutes - 1 : -1;
    }
}
