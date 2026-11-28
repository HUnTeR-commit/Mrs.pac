import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class SpriteSheet
{
    private BufferedImage sheet;

    public SpriteSheet(String fileName)
    {
        try
        {
            sheet = ImageIO.read(new File(fileName));
        }
        catch (IOException e)
        {
            throw new RuntimeException(
                    "Unable to load: " + fileName, e);
        }
    }

    public BufferedImage getSprite(int x, int y, int width, int height)
    {
        return sheet.getSubimage(x, y, width, height);
    }
}