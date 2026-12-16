import java.util.*;

public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        // TODO: 扫描网格，遇到还没访问过的陆地就做一次 BFS，答案加 1
        int count = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == '1') {
                    count++;
                    bfs(grid, row, col);
                }
            }
        }
        return count;
    }

    private void bfs(char[][] grid, int row, int col) {
        // TODO: 从 (row, col) 出发，把这座岛上相连的陆地都标记为已访问
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[] {row, col});
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int currentRow = current[0];
            int currentCol = current[1];
            grid[currentRow][currentCol] = '0';
            if (currentRow - 1 >= 0 && grid[currentRow - 1][currentCol] == '1') {
                queue.add(new int[] {currentRow - 1, currentCol});
            }
            if (currentRow + 1 < grid.length && grid[currentRow + 1][currentCol] == '1') {
                queue.add(new int[] {currentRow + 1, currentCol});
            }
            if (currentCol - 1 >= 0 && grid[currentRow][currentCol - 1] == '1') {
                queue.add(new int[] {currentRow, currentCol - 1});
            }
            if (currentCol + 1 < grid[0].length && grid[currentRow][currentCol + 1] == '1') {
                queue.add(new int[] {currentRow, currentCol + 1});
            }
        }
    }

    public static void main(String[] args) {
        NumberOfIslands solver = new NumberOfIslands();

        char[][] grid1 = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        System.out.println(solver.numIslands(grid1)); // 期望 3

        char[][] grid2 = {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}
        };
        System.out.println(solver.numIslands(grid2)); // 期望 1

        char[][] grid3 = {
            {'0', '0'},
            {'0', '0'}
        };
        System.out.println(solver.numIslands(grid3)); // 期望 0
    }
}
