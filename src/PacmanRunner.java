import javax.swing.*;

public class PacmanRunner extends JFrame
{
    public PacmanRunner()
    {
        super("Pacman");

        getContentPane().add(new PacmanPanel());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        pack();

        setResizable(false);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new PacmanRunner());
    }
}