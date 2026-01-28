public class FourDirectionMaze {
    static void print(int sr, int er, int sc, int ec, String s, boolean[][] isVisited) {
        // Base case: if out of bounds or already visited
        if (sr < 0 || sc < 0 || sr > er || sc > ec || isVisited[sr][sc]) {
            return;
        }

        // If destination is reached, print the path
        if (sr == er && sc == ec) {
            System.out.println(s);
            return;
        }

        // Mark the current cell as visited
        isVisited[sr][sc] = true;

        // Move Down
        print(sr + 1, er, sc, ec, s + "D", isVisited);

        // Move Right
        print(sr, er, sc + 1, ec, s + "R", isVisited);

        // Move Left
        print(sr, er, sc - 1, ec, s + "L", isVisited);

        // Move Up
        print(sr - 1, er, sc, ec, s + "U", isVisited);

        // Backtrack: unmark the current cell as visited
        isVisited[sr][sc] = false;
    }

    public static void main(String[] args) {
        int row = 3;
        int col = 3;
        boolean[][] isVisited = new boolean[row][col]; // By default, all values are false
        print(0, row - 1, 0, col - 1, "", isVisited);
    }
}
