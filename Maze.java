public class Maze {

    private char[][] maze = {
            {'S', '.', '.', '#', '.'},
            {'#', '#', '.', '#', '.'},
            {'.', '.', '.', '.', '.'},
            {'.', '#', '#', '#', '.'},
            {'.', '.', '.', 'E', '.'}
    };

    public char[][] getMaze() {
        return maze;
    }

    public void displayMaze() {
        System.out.println("Maze:");
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}