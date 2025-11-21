import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Main extends JFrame {
    private ImagePanel imagePanel;

    private BufferedImage baseImage;
    private BufferedImage changedImage;

    public Main() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        initializeUI();
    }

    private void initializeUI() {
        setTitle("Lab 6");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        imagePanel = new ImagePanel();
        add(imagePanel, BorderLayout.CENTER);

        ControlPanel controlPanel = new ControlPanel(this);
        add(controlPanel, BorderLayout.EAST);

        setSize(1000, 500);
        setLocationRelativeTo(null);
    }

    public void loadImage(BufferedImage image) {
        this.baseImage = image;
        this.changedImage = ImageUtils.copyImage(image);
        imagePanel.setImage(changedImage);
        repaint();
    }

    public void resetImage() {
        if (baseImage != null) {
            changedImage = ImageUtils.copyImage(baseImage);
            imagePanel.setImage(changedImage);
            repaint();
        }
    }

    public void applyNoise(String noiseType) {
        if (changedImage == null) return;

        switch (noiseType) {
            case "Точки":
                changedImage = Noise.addDotNoise(changedImage);
                break;
            case "Линии":
                changedImage = Noise.addLineNoise(changedImage);
                break;
            case "Окружности":
                changedImage = Noise.addCircleNoise(changedImage);
                break;
        }
        imagePanel.setImage(changedImage);
        repaint();
    }

    public void applyDenoise(String filterType, int aperture) {
        if (changedImage == null) return;

        switch (filterType) {
            case "Равномерный":
                changedImage = NoiseReduction.applyUniformFilter(changedImage, aperture);
                break;
            case "Медианный":
                changedImage = NoiseReduction.applyMedianFilter(changedImage, aperture);
                break;
        }
        imagePanel.setImage(changedImage);
        repaint();
    }

    public void applySharpening() {
        if (changedImage == null) return;

        changedImage = Sharpness.apply(changedImage, 2);
        imagePanel.setImage(changedImage);
        repaint();
    }

    public void applySpecialEffect(String effect) {
        if (changedImage == null) return;

        switch (effect) {
            case "Волны":
                changedImage = Effect.applyWaveEffect(changedImage);
                break;
            case "Шар":
                changedImage = Effect.applyFishEye(changedImage);
                break;
        }
        imagePanel.setImage(changedImage);
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}