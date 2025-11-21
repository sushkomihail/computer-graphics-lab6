import java.awt.image.BufferedImage;

public class Effect {
    public static BufferedImage applyWaveEffect(BufferedImage image) {
        BufferedImage changedImage = new BufferedImage(image.getWidth(), image.getHeight(), image.getType());

        double frequency = 0.05;
        double amplitude = 10.0;

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int newY = y + (int)(amplitude * Math.cos(x * frequency));

                if (newY >= 0 && newY < image.getHeight()) {
                    changedImage.setRGB(x, newY, image.getRGB(x, y));
                }
            }
        }

        return changedImage;
    }

    public static BufferedImage applyFishEye(BufferedImage image) {
        BufferedImage changedImage = new BufferedImage(image.getWidth(), image.getHeight(), image.getType());

        float centerX = image.getWidth() / 2.0f;
        float centerY = image.getHeight() / 2.0f;

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                float nx = (x - centerX) / centerX;
                float ny = (y - centerY) / centerY;
                float radius = (float) Math.sqrt(nx * nx + ny * ny);

                if (radius > 1) {
                    changedImage.setRGB(x, y, image.getRGB(x, y));
                } else {
                    float theta = (float) Math.atan2(ny, nx);
                    float distortedRadius = (float) Math.pow(radius, 2);

                    float distortedX = distortedRadius * (float) Math.cos(theta);
                    float distortedY = distortedRadius * (float) Math.sin(theta);

                    int newX = (int) ((distortedX + 1.0f) * centerX);
                    int newY = (int) ((distortedY + 1.0f) * centerY);

                    newX = Math.max(0, Math.min(image.getWidth() - 1, newX));
                    newY = Math.max(0, Math.min(image.getHeight() - 1, newY));

                    changedImage.setRGB(x, y, image.getRGB(newX, newY));
                }
            }
        }

        return changedImage;
    }
}