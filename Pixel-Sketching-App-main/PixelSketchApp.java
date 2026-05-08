import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class PixelSketchApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Pixel Sketching App");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(750, 700);
            frame.setLayout(null);

            PixelPanel pixelPanel = new PixelPanel(32, 32, 15);
            pixelPanel.setBounds(10, 10, 480, 480);

            // === Color Buttons ===
            Color[] primaryColors = {
                Color.BLACK, Color.RED, Color.BLUE, Color.GREEN,
                Color.YELLOW, Color.ORANGE, Color.MAGENTA, Color.CYAN
            };
            String[] colorNames = {
                "Black", "Red", "Blue", "Green", "Yellow", "Orange", "Magenta", "Cyan"
            };

            int x = 510, y = 20;
            for (int i = 0; i < primaryColors.length; i++) {
                JButton colorBtn = new JButton(colorNames[i]);
                colorBtn.setBackground(primaryColors[i]);
                colorBtn.setForeground(Color.WHITE);
                colorBtn.setBounds(x, y + (i * 35), 100, 30);
                Color chosen = primaryColors[i];
                colorBtn.addActionListener(e -> pixelPanel.setCurrentColorWithAlpha(chosen));
                frame.add(colorBtn);
            }

            // === Custom Color Picker ===
            JButton customColorBtn = new JButton("Custom Color");
            customColorBtn.setBounds(x, y + primaryColors.length * 35 + 10, 120, 30);
            customColorBtn.addActionListener(e -> {
                Color selected = JColorChooser.showDialog(frame, "Choose Color", Color.BLACK);
                if (selected != null) {
                    pixelPanel.setCurrentColorWithAlpha(selected);
                }
            });
            frame.add(customColorBtn);

            // === Opacity Slider ===
            JLabel opacityLabel = new JLabel("Opacity:");
            opacityLabel.setBounds(x, y + primaryColors.length * 35 + 50, 100, 20);
            frame.add(opacityLabel);

            JSlider opacitySlider = new JSlider(0, 255, 255);
            opacitySlider.setBounds(x, y + primaryColors.length * 35 + 70, 120, 40);
            opacitySlider.setMajorTickSpacing(85);
            opacitySlider.setPaintTicks(true);
            opacitySlider.setPaintLabels(true);
            opacitySlider.addChangeListener(e -> pixelPanel.setOpacity(opacitySlider.getValue()));
            frame.add(opacitySlider);

            // === Brush Type Selection ===
            JLabel brushLabel = new JLabel("Brush:");
            brushLabel.setBounds(x, y + primaryColors.length * 35 + 120, 100, 20);
            frame.add(brushLabel);

            String[] brushes = {"Square", "Circle", "Spray"}; // Include Spray
            JComboBox<String> brushSelector = new JComboBox<>(brushes);
            brushSelector.setBounds(x, y + primaryColors.length * 35 + 140, 120, 30);
            brushSelector.addActionListener(e -> pixelPanel.setBrushType((String) brushSelector.getSelectedItem()));
            frame.add(brushSelector);

            // === Undo Button ===
            JButton undoBtn = new JButton("Undo");
            undoBtn.setBounds(x, y + primaryColors.length * 35 + 180, 120, 30);
            undoBtn.addActionListener(e -> pixelPanel.undoLastAction());
            frame.add(undoBtn);

            // === Save Button ===
            JButton saveBtn = new JButton("Save PNG");
            saveBtn.setBounds(x, y + primaryColors.length * 35 + 220, 120, 30);
            saveBtn.addActionListener(e -> pixelPanel.saveImage());
            frame.add(saveBtn);

            // === Eraser Button ===
            JButton eraserBtn = new JButton("Eraser");
            eraserBtn.setBounds(x, y + primaryColors.length * 35 + 260, 120, 30);
            eraserBtn.addActionListener(e -> pixelPanel.activateEraser());
            frame.add(eraserBtn);

            // === Clear All Button ===
            JButton clearBtn = new JButton("Clear All");
            clearBtn.setBounds(x, y + primaryColors.length * 35 + 300, 120, 30);
            clearBtn.addActionListener(e -> pixelPanel.clearGrid());
            frame.add(clearBtn);

            frame.add(pixelPanel);
            frame.setResizable(false);
            frame.setVisible(true);
        });
    }
}