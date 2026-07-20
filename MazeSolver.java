import java.util.LinkedList;
import java.util.Queue;

public class MazeSolver {

    class Node {
        int row, col, distance;

        Node(int row, int col, int distance) {
            this.row = row;
            this.col = col;
            this.distance = distance;
        }
    }

    public void findShortestPath(char[][] maze, int startRow, int startCol) {

        int rows = maze.length;
        int cols = maze[0].length;

        boolean[][] visited = new boolean[rows][cols];

        Queue<Node> queue = new LinkedList<>();

        queue.add(new Node(startRow, startCol, 0));
        visited[startRow][startCol] = true;

        int[] rowMove = {-1, 1, 0, 0};
        int[] colMove = {0, 0, -1, 1};

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            if (maze[current.row][current.col] == 'E') {
                System.out.println("Shortest Path Found!");
                System.out.println("Total Steps : " + current.distance);
                return;
            }

            for (int i = 0; i < 4; i++) {

                int newRow = current.row + rowMove[i];
                int newCol = current.col + colMove[i];

                if (newRow >= 0 && newRow < rows &&
                    newCol >= 0 && newCol < cols &&
                    !visited[newRow][newCol] &&
                    maze[newRow][newCol] != '#') {

                    visited[newRow][newCol] = true;
                    queue.add(new Node(newRow, newCol, current.distance + 1));
                }
            }
        }

        System.out.println("No Path Found");
    }
}