import java.awt.*;
import java.awt.image.BufferedImage;

public class Sharpness {
    public static BufferedImage apply(BufferedImage image, float k) {
        float[][] core = {
                {-k / 8, -k / 8, -k / 8},
                {-k / 8, k + 1, -k / 8},
                {-k / 8, -k / 8, -k / 8}
        };

        return applyConvolution(image, core);
    }

    private static BufferedImage applyConvolution(BufferedImage image, float[][] core) {
        BufferedImage result = new BufferedImage(image.getWidth(), image.getHeight(), image.getType());

        int halfCoreHeight = core.length / 2;
        int halfCoreWidth = core[0].length / 2;

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int totalRed = 0, totalGreen = 0, totalBlue = 0;
                float totalWeight = 0;

                for (int ky = -halfCoreHeight; ky < halfCoreHeight; ky++) {
                    for (int kx = -halfCoreWidth; kx < halfCoreWidth; kx++) {
                        int nx = x + kx;
                        int ny = y + ky;

                        if (nx >= 0 && nx < image.getWidth() && ny >= 0 && ny < image.getHeight()) {
                            Color color = new Color(image.getRGB(nx, ny));
                            float weight = core[ky + halfCoreHeight][kx + halfCoreWidth];

                            totalRed += (int) (color.getRed() * weight);
                            totalGreen += (int) (color.getGreen() * weight);
                            totalBlue += (int) (color.getBlue() * weight);
                            totalWeight += weight;
                        }
                    }
                }

                totalRed = ImageUtils.clampChannel((int) (totalRed / totalWeight));
                totalGreen = ImageUtils.clampChannel((int) (totalGreen / totalWeight));
                totalBlue = ImageUtils.clampChannel((int) (totalBlue / totalWeight));
                Color newColor = new Color(totalRed, totalGreen, totalBlue);
                result.setRGB(x, y, newColor.getRGB());
            }
        }

        return result;
    }
}