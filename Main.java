public class Main {
    public static void main(String[] args) {

        Maze maze = new Maze();
        maze.displayMaze();

        Robot robot = new Robot();

        MazeSolver solver = new MazeSolver();

        solver.findShortestPath(maze.getMaze(), robot.getStartRow(), robot.getStartCol());
    }
}