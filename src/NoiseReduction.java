import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Arrays;

public class NoiseReduction {
    public static BufferedImage applyUniformFilter(BufferedImage image, int apertureSize) {
        BufferedImage result = new BufferedImage(image.getWidth(), image.getHeight(), image.getType());
        int halfAperture = apertureSize / 2;

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int totalRed = 0, totalGreen = 0, totalBlue = 0;
                int corePixelsCount = 0;

                for (int ky = -halfAperture; ky <= halfAperture; ky++) {
                    for (int kx = -halfAperture; kx <= halfAperture; kx++) {
                        int nx = x + kx;
                        int ny = y + ky;

                        if (nx >= 0 && nx < image.getWidth() && ny >= 0 && ny < image.getHeight()) {
                            Color color = new Color(image.getRGB(nx, ny));
                            totalRed += color.getRed();
                            totalGreen += color.getGreen();
                            totalBlue += color.getBlue();
                            corePixelsCount++;
                        }
                    }
                }

                int avgRed = totalRed / corePixelsCount;
                int avgGreen = totalGreen / corePixelsCount;
                int avgBlue = totalBlue / corePixelsCount;
                Color newColor = new Color(avgRed, avgGreen, avgBlue);
                result.setRGB(x, y, newColor.getRGB());
            }
        }

        return result;
    }

    public static BufferedImage applyMedianFilter(BufferedImage image, int apertureSize) {
        BufferedImage result = new BufferedImage(image.getWidth(), image.getHeight(), image.getType());
        int halfAperture = apertureSize / 2;
        int apertureArea = apertureSize * apertureSize;

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int[] reds = new int[apertureArea];
                int[] greens = new int[apertureArea];
                int[] blues = new int[apertureArea];
                int corePixelsCount = 0;

                for (int ky = -halfAperture; ky <= halfAperture; ky++) {
                    for (int kx = -halfAperture; kx <= halfAperture; kx++) {
                        int nx = x + kx;
                        int ny = y + ky;

                        if (nx >= 0 && nx < image.getWidth() && ny >= 0 && ny < image.getHeight()) {
                            Color color = new Color(image.getRGB(nx, ny));
                            reds[corePixelsCount] = color.getRed();
                            greens[corePixelsCount] = color.getGreen();
                            blues[corePixelsCount] = color.getBlue();
                            corePixelsCount++;
                        }
                    }
                }

                Arrays.sort(reds, 0, corePixelsCount);
                Arrays.sort(greens, 0, corePixelsCount);
                Arrays.sort(blues, 0, corePixelsCount);

                int medianIndex = corePixelsCount / 2;
                int medianRed = reds[medianIndex];
                int medianGreen = greens[medianIndex];
                int medianBlue = blues[medianIndex];
                Color newColor = new Color(medianRed, medianGreen, medianBlue);
                result.setRGB(x, y, newColor.getRGB());
            }
        }

        return result;
    }
}