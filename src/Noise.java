import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class Noise {
    private static final Color COLOR = Color.WHITE;

    private static final Random random = new Random();

    public static BufferedImage addDotNoise(BufferedImage image) {
        BufferedImage changedImage = ImageUtils.copyImage(image);
        int width = image.getWidth();
        int height = image.getHeight();

        int noisePoints = (int)(width * height * 0.05f);

        for (int i = 0; i < noisePoints; i++) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            changedImage.setRGB(x, y, COLOR.getRGB());
        }

        return changedImage;
    }

    public static BufferedImage addLineNoise(BufferedImage image) {
        BufferedImage changedImage = ImageUtils.copyImage(image);
        int width = image.getWidth();
        int height = image.getHeight();

        int linesNumber = (int)(Math.max(width, height) * 0.1f);

        for (int i = 0; i < linesNumber; i++) {
            int x1 = random.nextInt(width);
            int y1 = random.nextInt(height);
            int x2 = x1 + random.nextInt(-25, 26);
            int y2 = y1 + random.nextInt(-25, 26);

            x2 = Math.max(0, Math.min(width - 1, x2));
            y2 = Math.max(0, Math.min(height - 1, y2));
            drawLine(changedImage, x1, y1, x2, y2);
        }

        return changedImage;
    }

    public static BufferedImage addCircleNoise(BufferedImage image) {
        BufferedImage changedImage = ImageUtils.copyImage(image);
        int width = image.getWidth();
        int height = image.getHeight();

        int circleCount = (int)(Math.max(width, height) * 0.05f);

        for (int i = 0; i < circleCount; i++) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            int radius = random.nextInt(5, 21);
            drawCircle(changedImage, x, y, radius);
        }

        return changedImage;
    }

    private static void drawLine(BufferedImage image, int x1, int y1, int x2, int y2) {
        Graphics g = image.createGraphics();
        g.setColor(COLOR);
        g.drawLine(x1, y1, x2, y2);
        g.dispose();
    }

    private static void drawCircle(BufferedImage image, int x, int y, int radius) {
        Graphics g = image.createGraphics();
        g.setColor(COLOR);
        g.drawOval(x, y, radius * 2, radius * 2);
        g.dispose();
    }
}