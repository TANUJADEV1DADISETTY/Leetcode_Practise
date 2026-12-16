class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {

        int[][] ans = new int[rows * cols][2];

        int[][] directions = {
            {0, 1},  // East
            {1, 0},  // South
            {0, -1}, // West
            {-1, 0}  // North
        };

        int count = 0;
        int steps = 1;
        int dir = 0;

        ans[count++] = new int[]{rStart, cStart};

        while (count < rows * cols) {

            for (int i = 0; i < 2; i++) {

                for (int j = 0; j < steps; j++) {

                    rStart += directions[dir][0];
                    cStart += directions[dir][1];

                    if (rStart >= 0 && rStart < rows &&
                        cStart >= 0 && cStart < cols) {

                        ans[count++] = new int[]{rStart, cStart};
                    }
                }

                dir = (dir + 1) % 4;
            }

            steps++;
        }

        return ans;
    }
}