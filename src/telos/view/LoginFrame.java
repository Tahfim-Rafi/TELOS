
package telos.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

import telos.dao.UserDAO;

public class LoginFrame extends JFrame {

    // COLOURS
    private final Color BG = new Color(247, 246, 252);
    private final Color CARD = new Color(255, 255, 255);
    private final Color INPUT = new Color(248, 247, 252);
    private final Color PINK = new Color(238, 65, 125);
    private final Color WHITE = new Color(35, 38, 75);
    private final Color MUTED = new Color(105, 105, 150);
    private final Color BORDER = new Color(225, 222, 242);

    private CardLayout cardLayout;
    private JPanel formCards;

    private JButton loginTab;
    private JButton registerTab;

    private JTextField loginEmail;
    private JPasswordField loginPassword;
    private JLabel loginMessage;

    private final UserDAO userDAO = new UserDAO();

    public LoginFrame() {
        setTitle("TELOS | Login");
        setSize(1100, 780);
        setMinimumSize(new Dimension(950, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);

        mainPanel.add(createHeader(), BorderLayout.NORTH);
        mainPanel.add(createContent(), BorderLayout.CENTER);

        setContentPane(mainPanel);
        setVisible(true);
    }

    // HEADER
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG);
        header.setBorder(new EmptyBorder(22, 45, 15, 45));

        JLabel logo = new JLabel("TELOS");
        logo.setFont(new Font("SansSerif", Font.BOLD, 27));
        logo.setForeground(WHITE);

        JLabel tagline = new JLabel("PLAN  ·  FOCUS  ·  ACHIEVE");
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 11));
        tagline.setForeground(MUTED);

        header.add(logo, BorderLayout.WEST);
        header.add(tagline, BorderLayout.EAST);

        return header;
    }

    // MAIN CONTENT
    private JPanel createContent() {
        JPanel content = new JPanel(new GridLayout(1, 2, 35, 0));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(15, 45, 35, 45));

        content.add(createLeftSection());
        content.add(createIllustration());

        return content;
    }

    // LEFT SIDE
    private JPanel createLeftSection() {
        JPanel left = new JPanel();
        left.setBackground(BG);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Ready to focus?");
        heading.setFont(new Font("SansSerif", Font.BOLD, 34));
        heading.setForeground(WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subheading = new JLabel("Let's get you started!");
        subheading.setFont(new Font("SansSerif", Font.BOLD, 18));
        subheading.setForeground(PINK);
        subheading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html>Pick up where you left off, finish your tasks<br>" +
                        "and keep your XP streak alive.</html>"
        );
        description.setFont(new Font("SansSerif", Font.PLAIN, 13));
        description.setForeground(MUTED);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        left.add(Box.createVerticalStrut(25));
        left.add(heading);
        left.add(Box.createVerticalStrut(10));
        left.add(subheading);
        left.add(Box.createVerticalStrut(10));
        left.add(description);
        left.add(Box.createVerticalStrut(25));

        left.add(createAuthCard());

        return left;
    }

    // AUTHENTICATION CARD
    private JPanel createAuthCard() {
        RoundedPanel card = new RoundedPanel(25, CARD);
        card.setLayout(new BorderLayout(0, 15));
        card.setBorder(new EmptyBorder(20, 22, 20, 22));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel tabs = new JPanel(new GridLayout(1, 2, 10, 0));
        tabs.setOpaque(false);

        loginTab = createTab("Login", true);
        registerTab = createTab("Register", false);

        loginTab.addActionListener(e -> showLogin());
        registerTab.addActionListener(e -> showRegister());

        tabs.add(loginTab);
        tabs.add(registerTab);

        cardLayout = new CardLayout();
        formCards = new JPanel(cardLayout);
        formCards.setOpaque(false);

        formCards.add(createLoginForm(), "LOGIN");

        formCards.add(new RegisterFrame(
                BG, CARD, INPUT, PINK, WHITE, MUTED, BORDER,
                this::showLogin
        ), "REGISTER");

        card.add(tabs, BorderLayout.NORTH);
        card.add(formCards, BorderLayout.CENTER);

        return card;
    }

    // LOGIN FORM
    private JPanel createLoginForm() {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = createLabel("Welcome back!", 21, WHITE, true);

        JLabel subtitle = createLabel(
                "Log in to continue your productivity journey.",
                12, MUTED, false
        );

        loginEmail = createTextField("Enter your email");
        loginPassword = createPasswordField();

        loginMessage = createMessageLabel();

        JButton loginButton = createMainButton("Login");
        loginButton.addActionListener(e -> login());

        JLabel bottom = createLink("New to TELOS? Create an account");

        bottom.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                showRegister();
            }
        });

        panel.add(title);
        panel.add(Box.createVerticalStrut(7));
        panel.add(subtitle);
        panel.add(Box.createVerticalStrut(23));

        addField(panel, "Email address", loginEmail);
        addField(panel, "Password", loginPassword);

        panel.add(Box.createVerticalStrut(8));
        panel.add(loginMessage);
        panel.add(Box.createVerticalStrut(12));
        panel.add(loginButton);
        panel.add(Box.createVerticalStrut(17));
        panel.add(bottom);

        return panel;
    }

    // TAB BUTTON
    private JButton createTab(String text, boolean selected) {
        JButton button = new JButton(text);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setBackground(selected ? PINK : INPUT);
        button.setForeground(selected ? Color.WHITE : WHITE);

        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void showLogin() {
        cardLayout.show(formCards, "LOGIN");

        loginTab.setBackground(PINK);
        loginTab.setForeground(Color.WHITE);

        registerTab.setBackground(INPUT);
        registerTab.setForeground(WHITE);
    }

    private void showRegister() {
        cardLayout.show(formCards, "REGISTER");

        loginTab.setBackground(INPUT);
        loginTab.setForeground(WHITE);

        registerTab.setBackground(PINK);
        registerTab.setForeground(Color.WHITE);
    }

    // TEXT FIELD
    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField();

        styleInput(field);
        field.setText(placeholder);
        field.setForeground(MUTED);

        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(WHITE);
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(MUTED);
                }
            }
        });

        return field;
    }

    private JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        styleInput(field);
        return field;
    }

    private void styleInput(JTextField field) {
        field.setBackground(INPUT);
        field.setForeground(WHITE);
        field.setCaretColor(PINK);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                new EmptyBorder(11, 12, 11, 12)
        ));

        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        field.setPreferredSize(new Dimension(300, 43));
    }

    // FIELD LAYOUT
    private void addField(JPanel panel, String label, JComponent field) {
        JLabel fieldLabel = createLabel(label, 12, WHITE, true);

        fieldLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(fieldLabel);
        panel.add(Box.createVerticalStrut(7));
        panel.add(field);
        panel.add(Box.createVerticalStrut(14));
    }

    // LABELS
    private JLabel createLabel(String text, int size, Color color, boolean bold) {
        JLabel label = new JLabel(text);

        label.setFont(new Font(
                "SansSerif",
                bold ? Font.BOLD : Font.PLAIN,
                size
        ));

        label.setForeground(color);
        return label;
    }

    private JLabel createLink(String text) {
        JLabel label = createLabel(text, 12, PINK, true);
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return label;
    }

    private JLabel createMessageLabel() {
        return createLabel(" ", 11, PINK, false);
    }

    // MAIN BUTTON
    private JButton createMainButton(String text) {
        JButton button = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(PINK);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        button.setPreferredSize(new Dimension(300, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        return button;
    }

    // LOGIN VALIDATION

    // LOGIN VALIDATION
    private void login() {

        String email = loginEmail.getText().trim();
        String password = new String(loginPassword.getPassword());

        // Check empty fields
        if (email.isEmpty() || email.equals("Enter your email")
                || password.isEmpty()) {

            loginMessage.setText("Please fill in all fields.");
            return;
        }

        // Check email format
        if (!email.contains("@") || !email.contains(".")) {

            loginMessage.setText("Please enter a valid email address.");
            return;
        }

        // Get the logged-in user's ID
        int userId = userDAO.getUserId(email, password);

        if (userId != -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome back to TELOS!",
                    "Login Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            new DashboardFrame(userId);
            dispose();

        } else {

            loginMessage.setText("Incorrect email or password.");
        }
    }


    // RIGHT SIDE IMAGE
    private JPanel createIllustration() {
        return new ImagePanel();
    }

    private class ImagePanel extends JPanel {

        private BufferedImage image;

        public ImagePanel() {
            setBackground(CARD);
            setOpaque(false);

            try {
                image = ImageIO.read(new File("assets/authImage.jpg"));
            } catch (Exception e) {
                System.out.println("Could not load assets/authImage.jpg");
            }
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int panelWidth = getWidth();
            int panelHeight = getHeight();

            RoundRectangle2D shape = new RoundRectangle2D.Double(
                    0, 0, panelWidth, panelHeight, 45, 45
            );

            // Clip image inside rounded corners
            g2.setClip(shape);

            if (image != null) {

                g2.setRenderingHint(
                        RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_BICUBIC
                );

                double imageRatio = (double) image.getWidth() / image.getHeight();
                double panelRatio = (double) panelWidth / panelHeight;

                int drawWidth;
                int drawHeight;

                if (imageRatio > panelRatio) {
                    drawHeight = panelHeight;
                    drawWidth = (int) (drawHeight * imageRatio);
                } else {
                    drawWidth = panelWidth;
                    drawHeight = (int) (drawWidth / imageRatio);
                }

                int x = (panelWidth - drawWidth) / 2;
                int y = (panelHeight - drawHeight) / 2;

                g2.drawImage(image, x, y, drawWidth, drawHeight, this);

            } else {
                g2.setColor(WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 18));
                g2.drawString("TELOS", 30, 40);

                g2.setFont(new Font("SansSerif", Font.PLAIN, 13));
                g2.drawString("Place authImage.jpg inside the assets folder.", 30, 65);
            }

            g2.dispose();

            // Rounded border
            Graphics2D border = (Graphics2D) g.create();

            border.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            border.setColor(BORDER);
            border.setStroke(new BasicStroke(2));
            border.draw(shape);

            border.dispose();
        }
    }

    // ROUNDED PANEL
    private class RoundedPanel extends JPanel {

        private final int radius;
        private final Color color;

        public RoundedPanel(int radius, Color color) {
            this.radius = radius;
            this.color = color;
            setOpaque(false);
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(color);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

            g2.dispose();

            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
