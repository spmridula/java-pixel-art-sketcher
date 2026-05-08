import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;
import java.util.Stack;
import javax.imageio.ImageIO;

public class PixelPanel extends JPanel implements MouseListener, MouseMotionListener {
    private final int rows, cols, pixelSize;
    private final Color[][] grid;
    private int alpha = 255;
    private Color baseColor = Color.BLACK;
    private Color currentColor = Color.BLACK;
    private String brushType = "Square";

    private final Stack<PixelAction> undoStack = new Stack<>();

    private final Random rand = new Random();

    public PixelPanel(int rows, int cols, int pixelSize) {
        this.rows = rows;
        this.cols = cols;
        this.pixelSize = pixelSize;
        this.grid = new Color[rows][cols];
        this.setPreferredSize(new Dimension(cols * pixelSize, rows * pixelSize));
        this.addMouseListener(this);
        this.addMouseMotionListener(this);
    }

    public void setCurrentColorWithAlpha(Color color) {
        this.baseColor = color;
        this.currentColor = new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

    public void setOpacity(int alpha) {
        this.alpha = alpha;
        this.currentColor = new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), alpha);
    }

    public void setBrushType(String type) {
        this.brushType = type;
    }

    public void activateEraser() {
        // Set current color to fully transparent white (erase)
        this.currentColor = new Color(255, 255, 255, 0);
    }

    public void clearGrid() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = null;
            }
        }
        undoStack.clear(); // clear undo history
        repaint();
    }

    private void paintPixel(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) return;

        Color prev = grid[row][col];
        grid[row][col] = currentColor;

        // Save action for undo, note coordinates: x=col, y=row
        undoStack.push(new PixelAction(col, row, prev));
        repaint();
    }

    private void sprayPixels(int col, int row) {
        // Spray 10 pixels randomly within a 5x5 area centered on (col, row)
        for (int i = 0; i < 10; i++) {
            int dx = rand.nextInt(5) - 2; // range [-2, 2]
            int dy = rand.nextInt(5) - 2;
            int nx = col + dx;
            int ny = row + dy;
            if (nx >= 0 && ny >= 0 && nx < cols && ny < rows) {
                Color prev = grid[ny][nx];
                grid[ny][nx] = currentColor;
                undoStack.push(new PixelAction(nx, ny, prev));
            }
        }
        repaint();
    }

    private void applyBrush(int x, int y) {
        int col = x / pixelSize;
        int row = y / pixelSize;

        switch (brushType) {
            case "Square":
                paintPixel(row, col);
                break;

            case "Circle":
                for (int dy = -1; dy <= 1; dy++) {
                    for (int dx = -1; dx <= 1; dx++) {
                        if (dx * dx + dy * dy <= 1) {
                            paintPixel(row + dy, col + dx);
                        }
                    }
                }
                break;

            case "Spray":
                sprayPixels(col, row);
                break;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                g.setColor(grid[row][col] != null ? grid[row][col] : Color.WHITE);
                g.fillRect(col * pixelSize, row * pixelSize, pixelSize, pixelSize);

                g.setColor(Color.GRAY);
                g.drawRect(col * pixelSize, row * pixelSize, pixelSize, pixelSize);
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        applyBrush(e.getX(), e.getY());
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        applyBrush(e.getX(), e.getY());
    }

    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {}

    public void undoLastAction() {
        if (!undoStack.isEmpty()) {
            PixelAction action = undoStack.pop();
            grid[action.y][action.x] = action.prevColor;
            repaint();
        }
    }

    public void saveImage() {
        BufferedImage image = new BufferedImage(cols * pixelSize, rows * pixelSize, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        this.paint(g2d);
        g2d.dispose();

        try {
            File output = new File("sketch_output.png");
            ImageIO.write(image, "png", output);
            JOptionPane.showMessageDialog(this, "Saved as sketch_output.png");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to save image: " + ex.getMessage());
        }
    }

    private static class PixelAction {
        int x, y;
        Color prevColor;

        PixelAction(int x, int y, Color prevColor) {
            this.x = x;
            this.y = y;
            this.prevColor = prevColor;
        }
    }
}