package telos.view;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;

public class LandingPage extends JFrame {

    static final Color PINK = Color.decode("#F1557A");
    static final Color DARK = new Color(30, 27, 55);
    static final Color MUTED = new Color(112, 105, 145);
    static final Color BG = new Color(250, 248, 255);
    static final Color SOFT = new Color(243, 240, 252);

    // Put your image next to the project and change the name here if needed
    static final String IMAGE_FILE = "assets/right.jpg";

    public LandingPage(Runnable onGetStarted) {
        setTitle("TELOS");
        setSize(1100, 720);
        setMinimumSize(new Dimension(850, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(25, 45, 25, 45));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(label("✦  TELOS", 27, true, DARK), BorderLayout.WEST);
        header.add(label("PLAN  ·  FOCUS  ·  ACHIEVE", 12, false, MUTED), BorderLayout.EAST);

        // HERO: left text + right image
        JPanel hero = new JPanel(new GridLayout(1, 2, 30, 0));
        hero.setOpaque(false);
        hero.setBorder(new EmptyBorder(30, 0, 30, 0));
        hero.add(createLeft(onGetStarted));
        hero.add(new ImagePanel(IMAGE_FILE));

        // FEATURES
        JPanel features = new JPanel(new GridLayout(1, 3, 18, 0));
        features.setOpaque(false);
        features.add(createFeature("01", "Manage Tasks", "Keep everything organized."));
        features.add(createFeature("02", "Take Challenges", "Build better habits."));
        features.add(createFeature("03", "Earn XP", "Celebrate your progress."));

        main.add(header, BorderLayout.NORTH);
        main.add(hero, BorderLayout.CENTER);
        main.add(features, BorderLayout.SOUTH);
        add(main);
    }

    // Left side: everything aligned to the left edge
    private JPanel createLeft(Runnable onGetStarted) {
        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        JLabel description = label(
                "<html>Turn your tasks into achievements,<br>"
                        + "build better habits and unlock your potential.</html>",
                17, false, MUTED);

        RoundedButton start = new RoundedButton("Get Started");
        start.setAlignmentX(Component.LEFT_ALIGNMENT);
        start.addActionListener(e -> onGetStarted.run());

        left.add(Box.createVerticalGlue());
        left.add(label("Procastinating?", 52, true, DARK));
        left.add(Box.createVerticalStrut(5));
        left.add(label("It's so last season!", 52, true, PINK));
        left.add(Box.createVerticalStrut(22));
        left.add(description);
        left.add(Box.createVerticalStrut(32));
        left.add(start);
        left.add(Box.createVerticalGlue());
        return left;
    }

    private JPanel createFeature(String number, String title, String description) {
        RoundedPanel panel = new RoundedPanel(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        panel.add(label(number, 13, true, PINK));
        panel.add(Box.createVerticalStrut(10));
        panel.add(label(title, 17, true, DARK));
        panel.add(Box.createVerticalStrut(6));
        panel.add(label(description, 13, false, MUTED));
        return panel;
    }

    // Makes a left-aligned label
    private static JLabel label(String text, int size, boolean bold, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, size));
        l.setForeground(color);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    // Right section: image fills the whole area (cropped to fit, rounded corners)
    static class ImagePanel extends JPanel {
        private BufferedImage image;

        ImagePanel(String path) {
            setOpaque(false);
            try {
                image = ImageIO.read(new File(path));
            } catch (Exception e) {
                image = null; // image missing -> plain color is shown
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);

            int w = getWidth();
            int h = getHeight();
            g2.setClip(new RoundRectangle2D.Float(0, 0, w, h, 30, 30));

            if (image == null) {
                g2.setColor(SOFT);
                g2.fillRect(0, 0, w, h);
            } else {
                // scale so the image covers the whole panel, centered
                double scale = Math.max((double) w / image.getWidth(), (double) h / image.getHeight());
                int iw = (int) (image.getWidth() * scale);
                int ih = (int) (image.getHeight() * scale);
                g2.drawImage(image, (w - iw) / 2, (h - ih) / 2, iw, ih, null);
            }
            g2.dispose();
        }
    }

    // Panel with rounded corners
    static class RoundedPanel extends JPanel {
        private final Color color;

        RoundedPanel(Color color) {
            this.color = color;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            g2.dispose();
        }
    }

    // Button with rounded corners
    static class RoundedButton extends JButton {

        RoundedButton(String text) {
            super(text);
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorder(new EmptyBorder(14, 25, 14, 25));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isRollover() ? PINK.darker() : PINK);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            g2.dispose();
            super.paintComponent(g);
        }
    }

}