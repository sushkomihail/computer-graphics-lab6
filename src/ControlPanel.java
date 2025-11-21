import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ControlPanel extends JPanel {
    private static final String[] NOISE_TYPES = {"Точки", "Линии", "Окружности"};
    private static final String[] NOISE_REDUCTION_TYPES = {"Равномерный", "Медианный"};
    private static final String[] EFFECTS = {"Волны", "Шар"};

    private final Main app;
    private JComboBox<String> noiseComboBox;
    private JComboBox<String> noiseReductionComboBox;
    private JSpinner apertureSpinner;
    private JComboBox<String> sharpeningComboBox;
    private JComboBox<String> effectsComboBox;

    public ControlPanel(Main app) {
        this.app = app;
        createUi();
    }

    private void createUi() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(350, 600));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(createLoadImagePanel());
        add(Box.createRigidArea(new Dimension(0, 10)));

        add(createNoisePanel());
        add(Box.createRigidArea(new Dimension(0, 10)));

        add(createNoiseReductionPanel());
        add(Box.createRigidArea(new Dimension(0, 10)));

        add(createSharpeningPanel());
        add(Box.createRigidArea(new Dimension(0, 10)));

        add(createEffectsPanel());
        add(Box.createRigidArea(new Dimension(0, 10)));

        add(createResetPanel());
    }

    private JPanel createLoadImagePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JButton loadButton = new JButton("Загрузить изображение");
        loadButton.addActionListener(e -> loadImage());

        panel.add(loadButton, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createNoisePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Искусственный шум"));

        noiseComboBox = new JComboBox<>(NOISE_TYPES);

        JButton applyButton = new JButton("Применить шум");
        applyButton.addActionListener(e -> {
            String selectedNoise = (String) noiseComboBox.getSelectedItem();
            app.applyNoise(selectedNoise);
        });

        panel.add(noiseComboBox, BorderLayout.NORTH);
        panel.add(applyButton, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createNoiseReductionPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Подавление шума"));

        noiseReductionComboBox = new JComboBox<>(NOISE_REDUCTION_TYPES);
        apertureSpinner = new JSpinner(new SpinnerNumberModel(3, 3, 15, 2));

        JButton applyButton = new JButton("Применить фильтр");
        applyButton.addActionListener(e -> {
            String selectedFilter = (String) noiseReductionComboBox.getSelectedItem();
            int aperture = (int) apertureSpinner.getValue();
            app.applyDenoise(selectedFilter, aperture);
        });

        panel.add(noiseReductionComboBox);
        panel.add(createLabeledComponent("Апертура: ", apertureSpinner));
        panel.add(applyButton);

        return panel;
    }

    private JPanel createSharpeningPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Повышение резкости"));

        JButton applyButton = new JButton("Применить");
        applyButton.addActionListener(e -> app.applySharpening());

        panel.add(applyButton, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createEffectsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Спецэффекты"));

        effectsComboBox = new JComboBox<>(EFFECTS);

        JButton applyButton = new JButton("Применить эффект");
        applyButton.addActionListener(e -> {
            String selectedEffect = (String) effectsComboBox.getSelectedItem();
            app.applySpecialEffect(selectedEffect);
        });

        panel.add(effectsComboBox, BorderLayout.NORTH);
        panel.add(applyButton, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createResetPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JButton resetButton = new JButton("Сбросить изображение");
        resetButton.addActionListener(e -> app.resetImage());

        panel.add(resetButton, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createLabeledComponent(String label, JComponent component) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel(label), BorderLayout.WEST);
        panel.add(component, BorderLayout.CENTER);
        return panel;
    }

    private void loadImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Images", "jpg", "jpeg", "png", "gif", "bmp"));

        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                BufferedImage image = ImageIO.read(file);
                app.loadImage(image);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки изображения: " + ex.getMessage());
            }
        }
    }
}