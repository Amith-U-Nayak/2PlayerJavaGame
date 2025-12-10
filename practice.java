public class practice {

    static final int SIZE = 7;
    static int[][] grid = new int[SIZE][SIZE];

    // Players
    static Player p1 = new Player(0, 0, 6);
    static Player p2 = new Player(6, 0, 0);

    // ========== LOGIC FUNCTIONS FOR GUI ==========

    // Move player based on GUI direction
    static boolean movePlayerGUI(Player player, char direction) {

        int newX = player.x;
        int newY = player.y;

        switch (direction) {
            case 'U': newX--; break;
            case 'D': newX++; break;
            case 'L': newY--; break;
            case 'R': newY++; break;
            default: return false;
        }

        if (isValidMove(newX, newY)) {
            player.x = newX;
            player.y = newY;
            return true;
        }

        return false;
    }

    // Wall placement for GUI
    static boolean placeWallGUI(int row, int col, char direction) {

        // bounds check
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE)
            return false;

        if (grid[row][col] != 0)
            return false;

        if (direction == 'H') {
            if (col + 1 < SIZE && grid[row][col + 1] == 0) {
                grid[row][col] = 1;
                grid[row][col + 1] = 1;
                return true;
            }
        }

        if (direction == 'V') {
            if (row + 1 < SIZE && grid[row + 1][col] == 0) {
                grid[row][col] = 1;
                grid[row + 1][col] = 1;
                return true;
            }
        }

        return false;
    }

    // Checks if player can move to a cell
    static boolean isValidMove(int x, int y) {
        return (x >= 0 && x < SIZE &&
                y >= 0 && y < SIZE &&
                grid[x][y] == 0);
    }

    // Reset board if needed (GUI can call this later)
    static void resetGame() {
        grid = new int[SIZE][SIZE];
        p1.x = 0; p1.y = 0;
        p2.x = 6; p2.y = 0;
    }

    // ========== PLAYER CLASS (UNCHANGED) ==========
    static class Player {
        int x, y;          // Current position
        int boneRow;       // Goal row

        Player(int x, int y, int boneRow) {
            this.x = x;
            this.y = y;
            this.boneRow = boneRow;
        }
    }

    // No main() needed — GUI will run the game
}
