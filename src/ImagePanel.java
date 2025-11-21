import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class ImagePanel extends JPanel {
    private BufferedImage image;
    private double scale;

    public void setImage(BufferedImage image) {
        this.image = image;
        calculateScale();
        repaint();
    }

    private void calculateScale() {
        if (image == null) return;

        int panelWidth = getWidth();
        int panelHeight = getHeight();

        if (panelWidth == 0 || panelHeight == 0) return;

        double widthScale = (double) panelWidth / image.getWidth();
        double heightScale = (double) panelHeight / image.getHeight();
        scale = Math.min(widthScale, heightScale); // 90% от максимального размера
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (image != null) {
            Graphics2D g2d = (Graphics2D) g;

            int width = (int)(image.getWidth() * scale);
            int height = (int)(image.getHeight() * scale);
            int x = (getWidth() - width) / 2;
            int y = (getHeight() - height) / 2;

            g2d.drawImage(image, x, y, width, height, null);
        }
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x, y, width, height);
        calculateScale();
    }
}