import java.awt.*;
import javax.swing.*;

public class PacmanPanel extends JPanel
{
    private int[][] grid;
    private static final int TILE_SIZE = 25;

    public PacmanPanel()
    {
        PacmanMazeGenerator maze =
                new PacmanMazeGenerator(31, 21);

        maze.generate();
        grid = maze.getGrid();

        setBackground(Color.BLACK);

        setPreferredSize(new Dimension(
                grid[0].length * TILE_SIZE,
                grid.length * TILE_SIZE));
    }

    @Override
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        for (int row = 0; row < grid.length; row++)
        {
            for (int col = 0; col < grid[row].length; col++)
            {
                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;

                switch (grid[row][col])
                {
                    case PacmanMazeGenerator.WALL:
                        g.setColor(Color.BLUE);
                        break;

                    case PacmanMazeGenerator.PATH:
                        g.setColor(Color.BLACK);
                        break;

                    case PacmanMazeGenerator.GHOST:
                        g.setColor(Color.RED);
                        break;

                    case PacmanMazeGenerator.TELEPORT:
                        g.setColor(Color.MAGENTA);
                        break;

                    default:
                        g.setColor(Color.BLACK);
                }

                g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
            }
        }
    }
}