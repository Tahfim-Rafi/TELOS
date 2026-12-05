package telos.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.geom.*;

public class LoginFrame extends JFrame{

    //COLOURS

    private final Color BG = new Color(20, 19, 42);
    private final Color CARD = new Color(32, 30, 59);
    private final Color INPUT = new Color(25, 24, 49);
    private final Color PINK = new Color(245, 68, 117);
    private final Color WHITE = new Color(246, 244, 255);
    private final Color MUTED = new Color(166, 161, 199);
    private final Color BORDER = new Color(62, 58, 99);

    private CardLayout cardLayout;
    private JPanel formCards;

    private JButton loginTab;
    private JButton registerTab;

    private JLabel loginMessage;
    private JLabel registerMessage;

    private JTextField loginEmail;
    private JPasswordField loginPassword;

    private JTextField fullName;
    private JTextField registerEmail;
    private JTextField username;
    private JPasswordField registerPassword;
    private JPasswordField confirmPassword;

    //CONSTRUCTOR

    public LoginFrame() {

        setTitle("TELOS");
        setSize(1070, 780);
        setMinimumSize(new Dimension(950, 720));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        main.add(createHeader(), BorderLayout.NORTH);
        main.add(createContent(), BorderLayout.CENTER);

        setContentPane(main);
        setVisible(true);
    }

    //HEADER

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG);
        header.setBorder(new EmptyBorder(25, 35, 15, 30));

        JLabel logo = new JLabel("✦  TELOS");

        logo.setFont(new Font("SansSerif", Font.BOLD, 29));
        logo.setForeground(WHITE);

        JLabel navigation = new JLabel("PLAN  ·  FOCUS  ·  ACHIEVE");

        navigation.setFont(new Font("SansSerif", Font.PLAIN, 12));
        navigation.setForeground(MUTED);

        header.add(logo, BorderLayout.WEST);
        header.add(navigation, BorderLayout.EAST);

        return header;
    }
    //MAIN CONTENT

    private JPanel createContent() {

        JPanel content = new JPanel(new GridLayout(1, 2, 45, 0));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(15, 35, 25, 28));

        JScrollPane leftScroll = new JScrollPane(createLeftSection());
        leftScroll.setBorder(null);
        leftScroll.setOpaque(false);
        leftScroll.getViewport().setOpaque(false);
        leftScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        leftScroll.getVerticalScrollBar().setUnitIncrement(16);

        content.add(leftScroll);
        content.add(createIllustration());

        return content;
    }

    //LEFT SECTION

    private JPanel createLeftSection() {

        JPanel left = new JPanel();
        left.setBackground(BG);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        left.add(Box.createVerticalStrut(4));

        JLabel heading1 = new JLabel("Ready to focus?");
        heading1.setFont(new Font("SansSerif", Font.BOLD, 42));
        heading1.setForeground(WHITE);

        JLabel heading2 = new JLabel("Let's log you in!");
        heading2.setFont(new Font("SansSerif", Font.BOLD, 42));
        heading2.setForeground(PINK);

        JLabel description = new JLabel(
                "<html>Pick up where you left off, finish your tasks and keep your XP<br>" +
                        "streak alive.</html>"
        );

        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        description.setForeground(MUTED);

        heading1.setAlignmentX(Component.LEFT_ALIGNMENT);
        heading2.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        left.add(heading1);
        left.add(heading2);
        left.add(Box.createVerticalStrut(8));
        left.add(description);

        left.add(Box.createVerticalStrut(18));

        //Authentication card
        JPanel authCard = createAuthCard();

        authCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        authCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 700));

        left.add(authCard);

        left.add(Box.createVerticalGlue());

        return left;
    }

    //AUTHENTICATION CARD

    private JPanel createAuthCard() {

        RoundedPanel card = new RoundedPanel(25, CARD);

        card.setLayout(new BorderLayout(0, 15));
        card.setBorder(new EmptyBorder(20, 27, 20, 27));

        // Tabs
        JPanel tabs = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 0));
        tabs.setOpaque(false);

        loginTab = createTab("Login", true);
        registerTab = createTab("Register", false);

        loginTab.addActionListener(e -> showLogin());
        registerTab.addActionListener(e -> showRegister());

        tabs.add(loginTab);
        tabs.add(registerTab);

        JPanel tabContainer = new JPanel(new BorderLayout());
        tabContainer.setOpaque(false);
        tabContainer.setBorder(
                new MatteBorder(0, 0, 1, 0, BORDER)
        );

        tabContainer.add(tabs, BorderLayout.CENTER);

        //Form screens
        cardLayout = new CardLayout();
        formCards = new JPanel(cardLayout);
        formCards.setOpaque(false);

        formCards.add(createLoginForm(), "LOGIN");
        formCards.add(createRegisterForm(), "REGISTER");

        card.add(tabContainer, BorderLayout.NORTH);
        card.add(formCards, BorderLayout.CENTER);

        return card;
    }

    //LOGIN FORM

    private JPanel createLoginForm() {

        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalStrut(17));

        loginEmail = createTextField("you@example.com");
        loginPassword = createPasswordField();

        addField(panel, "Email", loginEmail);
        addPasswordField(panel, "Password", loginPassword);

        //Remember me and forgot password
        JPanel options = new JPanel(new BorderLayout());
        options.setOpaque(false);

        JCheckBox remember = new JCheckBox("Remember me");
        remember.setFont(new Font("SansSerif", Font.PLAIN, 13));
        remember.setForeground(MUTED);
        remember.setBackground(CARD);
        remember.setFocusPainted(false);
        remember.setSelected(true);
        remember.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton forgot = createLink("Forgot password?");

        forgot.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "Password recovery will be added later.",
                        "Forgot Password",
                        JOptionPane.INFORMATION_MESSAGE
                )
        );

        options.add(remember, BorderLayout.WEST);
        options.add(forgot, BorderLayout.EAST);

        options.setAlignmentX(Component.LEFT_ALIGNMENT);
        options.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

        panel.add(options);

        // Login button
        panel.add(Box.createVerticalStrut(20));

        JButton loginButton = createMainButton("Log in →");

        loginButton.addActionListener(e -> login());

        panel.add(loginButton);

        // Status message
        loginMessage = createMessageLabel();
        panel.add(Box.createVerticalStrut(8));
        panel.add(loginMessage);

        // Register link
        panel.add(Box.createVerticalStrut(5));

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        bottom.setOpaque(false);
        bottom.setAlignmentX(Component.LEFT_ALIGNMENT);
        bottom.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JLabel text = new JLabel("New to TELOS?");
        text.setFont(new Font("SansSerif", Font.PLAIN, 13));
        text.setForeground(MUTED);

        JButton registerLink = createLink("Create an account");

        registerLink.addActionListener(e -> showRegister());

        bottom.add(text);
        bottom.add(registerLink);

        panel.add(bottom);

        return panel;
    }

    //REGISTER FORM

    private JPanel createRegisterForm() {

        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalStrut(10));

        fullName = createTextField("Your full name");
        username = createTextField("Choose a username");
        registerEmail = createTextField("you@example.com");
        registerPassword = createPasswordField();
        confirmPassword = createPasswordField();

        addField(panel, "Full Name", fullName);
        addField(panel, "Username", username);
        addField(panel, "Email", registerEmail);
        addPasswordField(panel, "Password", registerPassword);
        addPasswordField(panel, "Confirm Password", confirmPassword);

        panel.add(Box.createVerticalStrut(5));

        JButton registerButton = createMainButton("Create account →");

        registerButton.addActionListener(e -> register());

        panel.add(registerButton);

        registerMessage = createMessageLabel();

        panel.add(Box.createVerticalStrut(8));
        panel.add(registerMessage);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        bottom.setOpaque(false);
        bottom.setAlignmentX(Component.LEFT_ALIGNMENT);
        bottom.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JLabel text = new JLabel("Already have an account?");
        text.setFont(new Font("SansSerif", Font.PLAIN, 13));
        text.setForeground(MUTED);

        JButton loginLink = createLink("Login");

        loginLink.addActionListener(e -> showLogin());

        bottom.add(text);
        bottom.add(loginLink);

        panel.add(Box.createVerticalStrut(5));
        panel.add(bottom);

        return panel;
    }

    //TAB MANAGEMENT

    private JButton createTab(String text, boolean selected) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setForeground(selected ? WHITE : MUTED);
        button.setBackground(CARD);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void showLogin() {

        cardLayout.show(formCards, "LOGIN");

        loginTab.setForeground(WHITE);
        registerTab.setForeground(MUTED);

        loginMessage.setText(" ");
    }

    private void showRegister() {

        cardLayout.show(formCards, "REGISTER");

        loginTab.setForeground(MUTED);
        registerTab.setForeground(WHITE);

        registerMessage.setText(" ");
    }

    //INPUT COMPONENTS

    private JTextField createTextField(String placeholder) {

        JTextField field = new JTextField();

        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setForeground(WHITE);
        field.setCaretColor(PINK);
        field.setBackground(INPUT);

        field.setBorder(new CompoundBorder(
                new LineBorder(BORDER, 1, true),
                new EmptyBorder(12, 15, 12, 15)
        ));

        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 53));
        field.setPreferredSize(new Dimension(350, 53));

        // Simple placeholder behaviour
        field.setText(placeholder);
        field.setForeground(new Color(125, 120, 155));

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
                    field.setForeground(new Color(125, 120, 155));
                }
            }
        });

        return field;
    }

    private JPasswordField createPasswordField() {

        JPasswordField field = new JPasswordField();

        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setForeground(WHITE);
        field.setCaretColor(PINK);
        field.setBackground(INPUT);

        field.setBorder(new CompoundBorder(
                new LineBorder(BORDER, 1, true),
                new EmptyBorder(12, 15, 12, 15)
        ));

        field.setEchoChar('•');

        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 53));
        field.setPreferredSize(new Dimension(350, 53));

        return field;
    }

    private void addField(JPanel panel, String labelText,
                          JTextField field) {

        JLabel label = createFieldLabel(labelText);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 53));

        panel.add(label);
        panel.add(Box.createVerticalStrut(8));
        panel.add(field);
        panel.add(Box.createVerticalStrut(15));
    }

    private void addPasswordField(JPanel panel, String labelText,
                                  JPasswordField field) {

        JLabel label = createFieldLabel(labelText);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Password field with Show button
        JPanel passwordPanel = new JPanel(new BorderLayout());
        passwordPanel.setBackground(INPUT);

        passwordPanel.setBorder(new LineBorder(BORDER, 1, true));
        passwordPanel.setPreferredSize(new Dimension(350, 53));
        passwordPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 53)
        );

        field.setBorder(new EmptyBorder(12, 15, 12, 5));

        JButton showButton = createLink("Show");

        showButton.setBorder(new EmptyBorder(0, 8, 0, 12));

        showButton.addActionListener(e -> {

            if (field.getEchoChar() == 0) {
                field.setEchoChar('•');
                showButton.setText("Show");
            } else {
                field.setEchoChar((char) 0);
                showButton.setText("Hide");
            }
        });

        passwordPanel.add(field, BorderLayout.CENTER);
        passwordPanel.add(showButton, BorderLayout.EAST);

        passwordPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(8));
        panel.add(passwordPanel);
        panel.add(Box.createVerticalStrut(15));
    }

    private JLabel createFieldLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        label.setForeground(MUTED);

        return label;
    }

    //BUTTONS

    private JButton createMainButton(String text) {

        JButton button = new JButton(text) {

            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(246, 75, 119),
                        getWidth(), getHeight(),
                        new Color(237, 65, 137)
                );

                g2.setPaint(gradient);

                g2.fillRoundRect(
                        0, 0, getWidth(), getHeight(),
                        15, 15
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 53));
        button.setPreferredSize(new Dimension(350, 53));

        return button;
    }

    private JButton createLink(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(PINK);
        button.setBackground(CARD);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JLabel createMessageLabel() {

        JLabel label = new JLabel(" ");

        label.setFont(new Font("SansSerif", Font.PLAIN, 11));
        label.setForeground(PINK);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    //LOGIN VALIDATION

    private void login() {

        String email = loginEmail.getText().trim();
        String password = new String(loginPassword.getPassword());

        if (email.isEmpty() || email.equals("you@example.com")
                || password.isEmpty()) {

            loginMessage.setText("Please fill in all fields.");
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            loginMessage.setText("Please enter a valid email.");
            return;
        }

        loginMessage.setText(
                "UI validated! Connect authentication to continue."
        );
    }

    //REGISTER VALIDATION

    private void register() {

        String name = fullName.getText().trim();
        String user = username.getText().trim();
        String userEmail = registerEmail.getText().trim();

        String password =
                new String(registerPassword.getPassword());

        String confirm =
                new String(confirmPassword.getPassword());

        if (name.isEmpty() || name.equals("Your full name")
                || user.isEmpty() || user.equals("Choose a username")
                || userEmail.isEmpty()
                || userEmail.equals("you@example.com")
                || password.isEmpty() || confirm.isEmpty()) {

            registerMessage.setText("Please fill in all fields.");
            return;
        }

        if (!userEmail.contains("@") || !userEmail.contains(".")) {
            registerMessage.setText("Enter a valid email address.");
            return;
        }

        if (password.length() < 6) {
            registerMessage.setText(
                    "Password must be at least 6 characters."
            );
            return;
        }

        if (!password.equals(confirm)) {
            registerMessage.setText("Passwords do not match.");
            return;
        }

        registerMessage.setText(
                "Details validated! Ready to create your account."
        );
    }

    //ROUNDED PANEL

    class RoundedPanel extends JPanel {

        private int radius;
        private Color color;

        RoundedPanel(int radius, Color color) {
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

            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(),
                    radius, radius
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    //RIGHT SIDE ILLUSTRATION

    class IllustrationPanel extends JPanel {

        IllustrationPanel() {
            setBackground(new Color(255, 179, 215));
            setOpaque(false);
        }

        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            // Clip everything inside rounded rectangle
            Shape clip = new RoundRectangle2D.Float(
                    0, 0, w, h, 28, 28
            );

            g2.setClip(clip);

            // Pink background
            g2.setColor(new Color(255, 179, 215));
            g2.fillRect(0, 0, w, h);

            // Grid
            g2.setColor(new Color(91, 56, 83));
            g2.setStroke(new BasicStroke(1));

            for (int i = 1; i < 4; i++) {

                int x = i * w / 4;
                int y = i * h / 4;

                g2.drawLine(x, 0, x, h);
                g2.drawLine(0, y, w, y);
            }

            // Top character
            drawTopCharacter(g2, w, h);

            // Left character
            drawLeftCharacter(g2, w, h);

            // Right character
            drawRightCharacter(g2, w, h);

            // Bottom character
            drawBottomCharacter(g2, w, h);

            // Stars
            drawStar(g2, w * 0.25, h * 0.10, 18);
            drawStar(g2, w * 0.82, h * 0.22, 15);
            drawStar(g2, w * 0.36, h * 0.38, 12);
            drawStar(g2, w * 0.15, h * 0.28, 8);
            drawStar(g2, w * 0.15, h * 0.78, 18);
            drawStar(g2, w * 0.82, h * 0.80, 18);

            g2.dispose();
        }

        private void drawTopCharacter(Graphics2D g, int w, int h) {

            int cx = w / 2;
            int y = -55;

            g.setColor(new Color(239, 112, 158));
            g.fillOval(cx - 113, y, 226, 270);

            g.setColor(new Color(29, 25, 52));
            g.fillOval(cx - 110, y - 80, 220, 225);

            g.setColor(new Color(157, 76, 49));
            g.fillOval(cx - 67, y - 40, 134, 190);

            g.setColor(new Color(29, 25, 52));

            g.fillOval(cx - 30, y + 60, 14, 21);
            g.fillOval(cx + 18, y + 60, 14, 21);
        }

        private void drawLeftCharacter(Graphics2D g, int w, int h) {

            int cy = h / 2;

            g.setColor(Color.WHITE);
            g.fillOval(-90, cy - 115, 275, 230);

            g.setColor(new Color(237, 111, 158));
            g.fillOval(-65, cy - 115, 250, 230);

            g.setColor(new Color(255, 176, 149));
            g.fillOval(-60, cy - 68, 160, 138);

            g.setColor(new Color(29, 25, 52));

            g.setStroke(new BasicStroke(5));
            g.drawRoundRect(20, cy - 55, 30, 48, 14, 14);
            g.drawRoundRect(20, cy + 8, 30, 48, 14, 14);

            g.setColor(new Color(245, 55, 42));
            g.fillRoundRect(25, cy - 50, 20, 38, 12, 12);
            g.fillRoundRect(25, cy + 13, 20, 38, 12, 12);
        }

        private void drawRightCharacter(Graphics2D g, int w, int h) {

            int cx = w + 30;
            int cy = h / 2;

            g.setColor(new Color(237, 111, 158));
            g.fillOval(cx - 196, cy - 130, 255, 245);

            g.setColor(new Color(0, 139, 102));
            g.fillOval(cx - 157, cy - 120, 230, 220);

            g.setColor(new Color(255, 239, 184));
            g.fillOval(cx - 121, cy - 75, 150, 135);

            g.setColor(new Color(29, 25, 52));

            g.fillOval(cx - 61, cy - 40, 18, 15);
            g.fillOval(cx - 61, cy + 7, 18, 15);
        }

        private void drawBottomCharacter(Graphics2D g, int w, int h) {

            int cx = w / 2;
            int y = h - 80;

            g.setColor(new Color(237, 111, 158));
            g.fillOval(cx - 125, y - 75, 250, 250);

            g.setColor(new Color(15, 15, 19));
            g.fillOval(cx - 125, y - 35, 250, 230);

            g.setColor(new Color(157, 76, 49));
            g.fillOval(cx - 73, y + 15, 146, 150);

            g.setColor(new Color(29, 25, 52));

            g.fillOval(cx - 32, y + 78, 14, 22);
            g.fillOval(cx + 20, y + 78, 14, 22);
        }

        private void drawStar(Graphics2D g, double x,
                              double y, int size) {

            g.setColor(Color.WHITE);

            Path2D star = new Path2D.Double();

            star.moveTo(x, y - size);
            star.curveTo(x + 3, y - 3, x + 3, y - 3,
                    x + size, y);

            star.curveTo(x + 3, y + 3, x + 3, y + 3,
                    x, y + size);

            star.curveTo(x - 3, y + 3, x - 3, y + 3,
                    x - size, y);

            star.curveTo(x - 3, y - 3, x - 3, y - 3,
                    x, y - size);

            star.closePath();

            g.fill(star);
        }
    }

    private JPanel createIllustration() {

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);

        IllustrationPanel illustration = new IllustrationPanel();

        wrapper.add(illustration, BorderLayout.CENTER);

        return wrapper;
    }

    //MAIN METHOD

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                e.printStackTrace();
            }

            new LoginFrame();
        });
    }
}



